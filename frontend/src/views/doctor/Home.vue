<template>
  <div class="home">
    <div class="welcome-card glass">
      <div class="welcome-content">
        <h2 class="title-font">欢迎回来，{{ user.name }}医生</h2>
        <p>今日工作顺利</p>
      </div>
    </div>
    
    <el-row :gutter="16">
      <el-col :span="8">
        <div class="stat-card glass">
          <div class="stat-icon today">
            <i class="fa-solid fa-calendar"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ todayAppointments }}</div>
            <div class="stat-label">今日预约</div>
          </div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card glass">
          <div class="stat-icon pending">
            <i class="fa-solid fa-clock"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ pendingCount }}</div>
            <div class="stat-label">待接诊</div>
          </div>
        </div>
      </el-col>
      <el-col :span="8">
        <div class="stat-card glass">
          <div class="stat-icon completed">
            <i class="fa-solid fa-check-circle"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ completedCount }}</div>
            <div class="stat-label">已接诊</div>
          </div>
        </div>
      </el-col>
    </el-row>
    
    <div class="quick-card glass">
      <h3 class="title-font">快速操作</h3>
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
export default {
  name: 'DoctorHome',
  data() {
    return {
      user: JSON.parse(localStorage.getItem('user') || '{}'),
      todayAppointments: 12,
      pendingCount: 5,
      completedCount: 7,
      quickNav: [
        { name: '今日预约', icon: 'fa-solid fa-users', path: '/doctor/appointments' },
        { name: '我的排班', icon: 'fa-solid fa-calendar', path: '/doctor/schedule' },
        { name: '病历管理', icon: 'fa-solid fa-file-text', path: '/doctor/records' },
        { name: '个人中心', icon: 'fa-solid fa-user', path: '/doctor/profile' }
      ]
    }
  },
  methods: {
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
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: var(--spacing-md);
  font-size: 28px;
  color: white;
}

.stat-icon.today {
  background: var(--primary-color);
}

.stat-icon.pending {
  background: var(--accent-color);
}

.stat-icon.completed {
  background: var(--primary-light);
  color: var(--text-primary);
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