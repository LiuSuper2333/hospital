<template>
  <div class="home">
    <div class="welcome-card glass">
      <div class="welcome-content">
        <h2 class="title-font">欢迎使用医院挂号预约系统</h2>
        <p>便捷预约，健康随行</p>
        <el-button type="primary" @click="goToDepartments">立即挂号</el-button>
      </div>
    </div>
    
    <el-row :gutter="16">
      <el-col :span="8">
        <div class="stat-card glass">
          <div class="stat-icon">
            <i class="fa-solid fa-users"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.patientCount }}</div>
            <div class="stat-label">患者人数</div>
          </div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card glass">
          <div class="stat-icon">
            <i class="fa-solid fa-stethoscope"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.doctorCount }}</div>
            <div class="stat-label">医生人数</div>
          </div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card glass">
          <div class="stat-icon">
            <i class="fa-solid fa-calendar-check"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.appointmentCount }}</div>
            <div class="stat-label">今日预约</div>
          </div>
        </div>
      </el-col>
    </el-row>
    
    <div class="quick-card glass">
      <h3 class="title-font">快速导航</h3>
      <el-row :gutter="16">
        <el-col :span="6" v-for="item in quickNav" :key="item.name">
          <div class="quick-item" @click="handleQuickNav(item.path)">
            <i :class="item.icon"></i>
            <span>{{ item.name }}</span>
          </div>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script>
import { doctorAPI, statisticsAPI } from '../../api'

export default {
  name: 'PatientHome',
  data() {
    return {
      stats: {
        patientCount: 0,
        doctorCount: 0,
        appointmentCount: 0
      },
      quickNav: [
        { name: '科室列表', icon: 'fa-solid fa-building', path: '/patient/departments' },
        { name: '我的预约', icon: 'fa-solid fa-calendar', path: '/patient/appointments' },
        { name: '个人中心', icon: 'fa-solid fa-user', path: '/patient/profile' }
      ]
    }
  },
  async created() {
    await this.loadStats()
  },
  methods: {
    async loadStats() {
      try {
        const doctors = await doctorAPI.getAll()
        this.stats.doctorCount = doctors.length
        
        const stats = await statisticsAPI.get()
        this.stats.patientCount = stats.patientCount || 0
        this.stats.appointmentCount = stats.appointmentCount || 0
      } catch (e) {
        console.error('加载统计数据失败:', e)
      }
    },
    goToDepartments() {
      this.$router.push('/patient/departments')
    },
    handleQuickNav(path) {
      this.$router.push(path)
    }
  }
}
</script>

<style scoped>
.home {
  padding: var(--spacing-md);
}

.welcome-card {
  background: linear-gradient(135deg, rgba(21, 185, 170, 0.9) 0%, rgba(168, 230, 207, 0.9) 100%);
  color: white;
  text-align: center;
  padding: var(--spacing-xl);
  margin-bottom: var(--spacing-md);
}

.welcome-content h2 {
  font-size: 28px;
  margin-bottom: var(--spacing-xs);
}

.welcome-content p {
  font-size: 16px;
  margin-bottom: var(--spacing-md);
  opacity: 0.9;
}

.stat-card {
  display: flex;
  align-items: center;
  padding: var(--spacing-md);
  margin-bottom: var(--spacing-md);
}

.stat-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: rgba(21, 185, 170, 0.15);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: var(--spacing-md);
  font-size: 28px;
  color: var(--primary-color);
}

.stat-info {
  flex: 1;
}

.stat-value {
  font-size: 24px;
  font-weight: bold;
  color: var(--text-primary);
}

.stat-label {
  font-size: 14px;
  color: var(--text-secondary);
}

.dark-mode & .stat-value {
  color: var(--text-dark);
}

.dark-mode & .stat-label {
  color: rgba(255, 255, 255, 0.6);
}

.quick-card {
  margin-top: var(--spacing-md);
  padding: var(--spacing-md);
}

.quick-card h3 {
  margin-bottom: var(--spacing-md);
  font-size: 16px;
  color: var(--text-primary);
}

.dark-mode & .quick-card h3 {
  color: var(--text-dark);
}

.quick-item {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: var(--spacing-md);
  border-radius: var(--radius-md);
  background: rgba(21, 185, 170, 0.05);
  cursor: pointer;
  transition: all 0.3s ease;
}

.quick-item:hover {
  background: rgba(21, 185, 170, 0.15);
  transform: translateY(-2px);
}

.quick-item i {
  font-size: 32px;
  color: var(--primary-color);
  margin-bottom: var(--spacing-xs);
}

.quick-item span {
  font-size: 14px;
  color: var(--text-primary);
}

.dark-mode & .quick-item span {
  color: var(--text-dark);
}
</style>