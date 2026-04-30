<template>
  <div class="schedule">
    <el-card>
      <div class="card-header">
        <h3>{{ doctorName }} - 预约挂号</h3>
        <el-button type="primary" @click="goBack">返回医生列表</el-button>
      </div>
      
      <div class="date-selector">
        <span>选择日期：</span>
        <el-date-picker v-model="selectedDate" type="date" :picker-options="pickerOptions" />
      </div>
      
      <div v-if="schedules.length > 0" class="schedule-list">
        <h4>{{ formatDate(selectedDate) }} 排班信息</h4>
        <el-row :gutter="20">
          <el-col :span="8" v-for="schedule in schedules" :key="schedule.id">
            <div class="schedule-card" :class="{ disabled: schedule.remainingQuota <= 0 }">
              <div class="time-slot">{{ schedule.timeSlot }}</div>
              <div class="quota-info">
                <span>总号源：{{ schedule.totalQuota }}</span>
                <span>剩余：{{ schedule.remainingQuota }}</span>
              </div>
              <el-button 
                type="primary" 
                :disabled="schedule.remainingQuota <= 0"
                @click="makeAppointment(schedule.id)">
                {{ schedule.remainingQuota > 0 ? '立即预约' : '号源已满' }}
              </el-button>
            </div>
          </el-col>
        </el-row>
      </div>
      <div v-else class="empty">
        <i class="el-icon-calendar"></i>
        <p>该日期暂无排班</p>
      </div>
    </el-card>
  </div>
</template>

<script>
import { scheduleAPI, doctorAPI, appointmentAPI } from '../../api'

export default {
  name: 'PatientSchedule',
  data() {
    return {
      doctorName: '',
      selectedDate: new Date(),
      schedules: [],
      pickerOptions: {
        disabledDate: (date) => {
          return date < new Date(new Date().toDateString())
        }
      }
    }
  },
  async created() {
    await this.loadDoctorInfo()
    await this.loadSchedules()
  },
  watch: {
    selectedDate() {
      this.loadSchedules()
    }
  },
  methods: {
    async loadDoctorInfo() {
      const doctorId = this.$route.params.doctorId
      try {
        const doctor = await doctorAPI.getById(doctorId)
        this.doctorName = doctor.name
      } catch (e) {
        this.$message.error('加载医生信息失败')
      }
    },
    async loadSchedules() {
      const doctorId = this.$route.params.doctorId
      const dateStr = this.formatDate(this.selectedDate)
      try {
        this.schedules = await scheduleAPI.getByDoctorAndDate(doctorId, dateStr)
      } catch (e) {
        this.$message.error('加载排班信息失败')
      }
    },
    formatDate(date) {
      const d = new Date(date)
      return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
    },
    goBack() {
      this.$router.go(-1)
    },
    async makeAppointment(scheduleId) {
      const user = JSON.parse(localStorage.getItem('user'))
      const doctorId = this.$route.params.doctorId
      
      try {
        await appointmentAPI.create({
          userId: user.id,
          doctorId: parseInt(doctorId),
          scheduleId: scheduleId
        })
        this.$message.success('预约成功')
        await this.loadSchedules()
      } catch (e) {
        this.$message.error('预约失败: ' + (e.response?.data?.message || e.message))
      }
    }
  }
}
</script>

<style scoped>
.schedule {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.date-selector {
  display: flex;
  align-items: center;
  gap: 15px;
  margin-bottom: 20px;
}

.date-selector span {
  font-size: 14px;
  color: #666;
}

.schedule-list h4 {
  margin-bottom: 15px;
  font-size: 16px;
  color: #333;
}

.schedule-card {
  background: #f8f9fa;
  border-radius: 10px;
  padding: 20px;
  margin-bottom: 20px;
  text-align: center;
}

.schedule-card.disabled {
  opacity: 0.6;
}

.time-slot {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  margin-bottom: 15px;
}

.quota-info {
  display: flex;
  justify-content: space-around;
  margin-bottom: 15px;
  font-size: 14px;
}

.quota-info span:first-child {
  color: #666;
}

.quota-info span:last-child {
  color: #667eea;
  font-weight: bold;
}

.empty {
  text-align: center;
  padding: 40px;
  color: #999;
}

.empty i {
  font-size: 48px;
  margin-bottom: 15px;
}
</style>