<template>
  <div class="appointments">
    <el-card>
      <div class="card-header">
        <h3>今日预约患者列表</h3>
        <span class="date">{{ today }}</span>
      </div>
      
      <el-table :data="appointments" border>
        <el-table-column prop="id" label="预约编号" />
        <el-table-column prop="patientName" label="患者姓名" />
        <el-table-column prop="patientPhone" label="联系电话" />
        <el-table-column prop="timeSlot" label="时段" />
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 0 ? 'warning' : 'success'">
              {{ scope.row.status === 0 ? '待接诊' : '已接诊' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button v-if="scope.row.status === 0" type="primary" size="small" @click="handleConsult(scope.row)">接诊</el-button>
            <el-button type="primary" size="small" @click="showRecord(scope.row)">病历</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog title="接诊确认" :visible.sync="showConsultDialog" width="400px">
      <div class="consult-info">
        <p><span>患者：</span>{{ currentAppointment?.patientName }}</p>
        <p><span>电话：</span>{{ currentAppointment?.patientPhone }}</p>
        <p><span>时段：</span>{{ currentAppointment?.timeSlot }}</p>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showConsultDialog = false">取消</el-button>
        <el-button type="primary" @click="confirmConsult">确认接诊</el-button>
      </div>
    </el-dialog>
    
    <el-dialog title="病历录入" :visible.sync="showRecordDialog" width="600px">
      <el-form :model="recordForm" ref="recordForm" label-width="80px">
        <el-form-item label="症状描述">
          <el-textarea v-model="recordForm.symptoms" rows="3" />
        </el-form-item>
        <el-form-item label="诊断结果">
          <el-textarea v-model="recordForm.diagnosis" rows="3" />
        </el-form-item>
        <el-form-item label="医嘱">
          <el-textarea v-model="recordForm.advice" rows="3" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showRecordDialog = false">取消</el-button>
        <el-button type="primary" @click="saveRecord">保存病历</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { appointmentAPI, userAPI, scheduleAPI, medicalRecordAPI } from '../../api'

export default {
  name: 'DoctorAppointments',
  data() {
    return {
      today: '',
      appointments: [],
      showConsultDialog: false,
      showRecordDialog: false,
      currentAppointment: null,
      recordForm: {
        symptoms: '',
        diagnosis: '',
        advice: ''
      },
      userMap: {},
      scheduleMap: {}
    }
  },
  async created() {
    const date = new Date()
    this.today = `${date.getFullYear()}年${date.getMonth() + 1}月${date.getDate()}日`
    await this.loadAppointments()
  },
  methods: {
    async loadAppointments() {
      const user = JSON.parse(localStorage.getItem('user'))
      const today = new Date()
      const dateStr = `${today.getFullYear()}-${String(today.getMonth() + 1).padStart(2, '0')}-${String(today.getDate()).padStart(2, '0')}`
      
      try {
        const data = await appointmentAPI.getByDoctorAndDate(user.id, dateStr)
        this.appointments = data
        await this.loadRelatedData()
      } catch (e) {
        this.$message.error('加载预约列表失败')
      }
    },
    async loadRelatedData() {
      const userIds = [...new Set(this.appointments.map(a => a.userId))]
      const scheduleIds = [...new Set(this.appointments.map(a => a.scheduleId))]
      
      for (const id of userIds) {
        try {
          const user = await userAPI.getById(id)
          this.userMap[id] = user
        } catch (e) {}
      }
      
      for (const id of scheduleIds) {
        try {
          const schedule = await scheduleAPI.getById(id)
          this.scheduleMap[id] = schedule
        } catch (e) {}
      }
      
      this.appointments = this.appointments.map(a => ({
        ...a,
        patientName: this.userMap[a.userId]?.name || '未知',
        patientPhone: this.userMap[a.userId]?.phone || '',
        timeSlot: this.scheduleMap[a.scheduleId]?.timeSlot || ''
      }))
    },
    handleConsult(appointment) {
      this.currentAppointment = appointment
      this.showConsultDialog = true
    },
    async confirmConsult() {
      try {
        await appointmentAPI.complete(this.currentAppointment.id)
        this.$message.success('接诊成功')
        this.showConsultDialog = false
        await this.loadAppointments()
      } catch (e) {
        this.$message.error('接诊失败')
      }
    },
    showRecord(appointment) {
      this.currentAppointment = appointment
      this.recordForm = { symptoms: '', diagnosis: '', advice: '' }
      this.showRecordDialog = true
    },
    async saveRecord() {
      const user = JSON.parse(localStorage.getItem('user'))
      try {
        await medicalRecordAPI.create({
          appointmentId: this.currentAppointment.id,
          userId: this.currentAppointment.userId,
          doctorId: user.id,
          symptoms: this.recordForm.symptoms,
          diagnosis: this.recordForm.diagnosis,
          advice: this.recordForm.advice
        })
        this.$message.success('病历保存成功')
        this.showRecordDialog = false
        await appointmentAPI.complete(this.currentAppointment.id)
        await this.loadAppointments()
      } catch (e) {
        this.$message.error('保存失败')
      }
    }
  }
}
</script>

<style scoped>
.appointments {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.date {
  font-size: 14px;
  color: #666;
}

.consult-info p {
  margin-bottom: 10px;
}

.consult-info span {
  color: #999;
  margin-right: 10px;
}
</style>