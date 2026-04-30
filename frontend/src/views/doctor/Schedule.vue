<template>
  <div class="schedule">
    <el-card>
      <h3>我的排班</h3>
      
      <div class="date-selector">
        <span>选择日期：</span>
        <el-date-picker v-model="selectedDate" type="date" />
      </div>
      
      <div v-if="schedules.length > 0" class="schedule-list">
        <h4>{{ formatDate(selectedDate) }} 排班信息</h4>
        <el-table :data="schedules" border>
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
        </el-table>
      </div>
      <div v-else class="empty">
        <i class="el-icon-calendar"></i>
        <p>该日期暂无排班</p>
      </div>
    </el-card>
  </div>
</template>

<script>
import { scheduleAPI } from '../../api'

export default {
  name: 'DoctorSchedule',
  data() {
    return {
      selectedDate: new Date(),
      schedules: []
    }
  },
  async created() {
    await this.loadSchedules()
  },
  watch: {
    selectedDate() {
      this.loadSchedules()
    }
  },
  methods: {
    async loadSchedules() {
      const user = JSON.parse(localStorage.getItem('user'))
      const dateStr = this.formatDate(this.selectedDate)
      try {
        this.schedules = await scheduleAPI.getByDoctorAndDate(user.id, dateStr)
      } catch (e) {
        this.$message.error('加载排班信息失败')
      }
    },
    formatDate(date) {
      const d = new Date(date)
      return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
    }
  }
}
</script>

<style scoped>
.schedule {
  padding: 20px;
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