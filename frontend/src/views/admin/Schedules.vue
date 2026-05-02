<template>
  <div class="schedules">
    <el-card>
      <div class="card-header">
        <h3>排班管理</h3>
        <el-button type="primary" @click="showAddDialog = true">添加排班</el-button>
      </div>
      
      <div class="filter-bar">
        <el-select v-model="filterDoctor" placeholder="选择医生">
          <el-option label="全部" :value="0" />
          <el-option v-for="doctor in doctors" :key="doctor.id" :label="doctor.name" :value="doctor.id" />
        </el-select>
        <el-date-picker v-model="filterDate" type="date" placeholder="选择日期" />
        <el-button type="primary" @click="filterSchedules">筛选</el-button>
      </div>
      
      <el-table v-if="schedules.length > 0" :data="schedules" border>
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="doctorName" label="医生" />
        <el-table-column prop="date" label="日期" />
        <el-table-column prop="timeSlot" label="时段" />
        <el-table-column prop="totalQuota" label="总号源" />
        <el-table-column prop="remainingQuota" label="剩余号源" />
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '有效' : '无效' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="primary" size="small" @click="editSchedule(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="deleteSchedule(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div v-else class="empty-tip">
        <i class="fa-solid fa-calendar-days"></i>
        <p>未查询到班次！</p>
      </div>
    </el-card>
    
    <el-dialog title="添加排班" :visible.sync="showAddDialog" width="400px">
      <el-form :model="scheduleForm" ref="scheduleForm" label-width="80px">
        <el-form-item label="医生">
          <el-select v-model="scheduleForm.doctorId">
            <el-option v-for="doctor in doctors" :key="doctor.id" :label="doctor.name" :value="doctor.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="日期">
          <el-date-picker v-model="scheduleForm.date" type="date" />
        </el-form-item>
        <el-form-item label="时段">
          <el-select v-model="scheduleForm.timeSlot">
            <el-option label="上午 08:00-12:00" value="上午 08:00-12:00" />
            <el-option label="下午 14:00-18:00" value="下午 14:00-18:00" />
            <el-option label="晚上 18:00-21:00" value="晚上 18:00-21:00" />
          </el-select>
        </el-form-item>
        <el-form-item label="号源数">
          <el-input v-model="scheduleForm.totalQuota" type="number" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="saveSchedule">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { scheduleAPI, doctorAPI } from '../../api'

export default {
  name: 'AdminSchedules',
  data() {
    return {
      schedules: [],
      allSchedules: [],
      doctors: [],
      showAddDialog: false,
      filterDoctor: 0,
      filterDate: '',
      scheduleForm: {
        doctorId: '',
        date: '',
        timeSlot: '',
        totalQuota: 10
      }
    }
  },
  async created() {
    await this.loadData()
  },
  methods: {
    async loadData() {
      await Promise.all([this.loadSchedules(), this.loadDoctors()])
    },
    async loadSchedules() {
      try {
        const data = await scheduleAPI.getAll()
        this.allSchedules = data.map(s => ({
          ...s,
          doctorName: this.getDoctorName(s.doctorId),
          date: this.formatDate(s.date)
        }))
        this.schedules = [...this.allSchedules]
      } catch (e) {
        this.$message.error('加载排班列表失败')
      }
    },
    async loadDoctors() {
      try {
        this.doctors = await doctorAPI.getAll()
      } catch (e) {
        this.$message.error('加载医生列表失败')
      }
    },
    getDoctorName(id) {
      const doctor = this.doctors.find(d => d.id === id)
      return doctor?.name || '未知'
    },
    formatDate(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`
    },
    filterSchedules() {
      let filtered = [...this.allSchedules]
      if (this.filterDoctor > 0) {
        filtered = filtered.filter(s => s.doctorId === this.filterDoctor)
      }
      if (this.filterDate) {
        const dateStr = this.formatDate(this.filterDate)
        filtered = filtered.filter(s => s.date === dateStr)
      }
      this.schedules = filtered
    },
    editSchedule(schedule) {
      this.scheduleForm = {
        doctorId: schedule.doctorId,
        date: schedule.date,
        timeSlot: schedule.timeSlot,
        totalQuota: schedule.totalQuota
      }
      this.scheduleForm.id = schedule.id
      this.showAddDialog = true
    },
    async saveSchedule() {
      try {
        if (this.scheduleForm.id) {
          const schedule = {
            id: this.scheduleForm.id,
            doctorId: this.scheduleForm.doctorId,
            date: new Date(this.scheduleForm.date),
            timeSlot: this.scheduleForm.timeSlot,
            totalQuota: this.scheduleForm.totalQuota,
            remainingQuota: this.scheduleForm.totalQuota,
            status: 1
          }
          await scheduleAPI.update(this.scheduleForm.id, schedule)
        } else {
          await scheduleAPI.create({
            doctorId: this.scheduleForm.doctorId,
            date: this.formatDate(this.scheduleForm.date),
            timeSlot: this.scheduleForm.timeSlot,
            totalQuota: this.scheduleForm.totalQuota
          })
        }
        this.$message.success('操作成功')
        this.showAddDialog = false
        this.scheduleForm = { doctorId: '', date: '', timeSlot: '', totalQuota: 10 }
        await this.loadSchedules()
      } catch (e) {
        this.$message.error('操作失败')
      }
    },
    async deleteSchedule(id) {
      this.$confirm('确定要删除该排班吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async () => {
        try {
          await scheduleAPI.delete(id)
          this.$message.success('删除成功')
          await this.loadSchedules()
        } catch (e) {
          this.$message.error('删除失败')
        }
      })
    }
  }
}
</script>

<style scoped>
.schedules {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.filter-bar {
  display: flex;
  gap: 15px;
  margin-bottom: 20px;
}

.empty-tip {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 20px;
  color: #999;
}

.empty-tip i {
  font-size: 48px;
  margin-bottom: 16px;
}

.empty-tip p {
  font-size: 14px;
}
</style>