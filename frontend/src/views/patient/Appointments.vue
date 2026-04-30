<template>
  <div class="appointments">
    <el-card>
      <h3>我的预约</h3>
      
      <el-tabs v-model="activeTab" type="border-card">
        <el-tab-pane label="全部" name="all">
          <el-table :data="allAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="就诊时段" />
            <el-table-column prop="status" label="状态">
              <template slot-scope="scope">
                <el-tag :type="getStatusType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button v-if="scope.row.status === 0" type="text" @click="cancelAppointment(scope.row.id)">取消预约</el-button>
                <span v-else>-</span>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="待就诊" name="pending">
          <el-table :data="pendingAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="就诊时段" />
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button type="text" @click="cancelAppointment(scope.row.id)">取消预约</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="已就诊" name="completed">
          <el-table :data="completedAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="就诊时段" />
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="已取消" name="canceled">
          <el-table :data="canceledAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="就诊时段" />
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script>
import { appointmentAPI, doctorAPI, scheduleAPI } from '../../api'

export default {
  name: 'PatientAppointments',
  data() {
    return {
      activeTab: 'all',
      appointments: [],
      doctorMap: {},
      scheduleMap: {}
    }
  },
  async created() {
    await this.loadAppointments()
  },
  computed: {
    allAppointments() {
      return this.formatAppointments(this.appointments)
    },
    pendingAppointments() {
      return this.formatAppointments(this.appointments.filter(a => a.status === 0))
    },
    completedAppointments() {
      return this.formatAppointments(this.appointments.filter(a => a.status === 1))
    },
    canceledAppointments() {
      return this.formatAppointments(this.appointments.filter(a => a.status === 2))
    }
  },
  methods: {
    async loadAppointments() {
      const user = JSON.parse(localStorage.getItem('user'))
      try {
        this.appointments = await appointmentAPI.getByUser(user.id)
        await this.loadRelatedData()
      } catch (e) {
        this.$message.error('加载预约列表失败')
      }
    },
    async loadRelatedData() {
      const doctorIds = [...new Set(this.appointments.map(a => a.doctorId || a.doctor_id))]
      const scheduleIds = [...new Set(this.appointments.map(a => a.scheduleId || a.schedule_id))]
      
      for (const id of doctorIds) {
        if (!id) continue
        try {
          const doctor = await doctorAPI.getById(id)
          this.doctorMap[id] = doctor
        } catch (e) {
          console.error(`获取医生信息失败，ID: ${id}`, e)
        }
      }
      
      for (const id of scheduleIds) {
        if (!id) continue
        try {
          const schedule = await scheduleAPI.getById(id)
          this.scheduleMap[id] = schedule
        } catch (e) {
          console.error(`获取排班信息失败，ID: ${id}`, e)
        }
      }
    },
    formatAppointments(appointments) {
      return appointments.map(a => {
        const doctorId = a.doctorId || a.doctor_id
        const scheduleId = a.scheduleId || a.schedule_id
        const doctor = this.doctorMap[doctorId]
        const schedule = this.scheduleMap[scheduleId]
        return {
          ...a,
          doctorName: doctor?.name || '未知',
          date: schedule?.date ? this.formatDate(schedule.date) : '',
          timeSlot: schedule?.timeSlot || schedule?.time_slot || ''
        }
      })
    },
    formatDate(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`
    },
    getStatusType(status) {
      switch (status) {
        case 0: return 'warning'
        case 1: return 'success'
        case 2: return 'info'
        default: return 'default'
      }
    },
    getStatusText(status) {
      switch (status) {
        case 0: return '待就诊'
        case 1: return '已就诊'
        case 2: return '已取消'
        default: return '未知'
      }
    },
    async cancelAppointment(id) {
      this.$confirm('确定要取消这个预约吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async () => {
        try {
          await appointmentAPI.cancel(id)
          this.$message.success('取消成功')
          await this.loadAppointments()
        } catch (e) {
          this.$message.error('取消失败')
        }
      })
    }
  }
}
</script>

<style scoped>
.appointments {
  padding: 20px;
}
</style>