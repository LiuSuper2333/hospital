<template>
  <div class="home">
    <div class="welcome-card glass">
      <div class="welcome-content">
        <h2 class="title-font">欢迎使用医院挂号预约系统管理后台</h2>
        <p>高效管理，便捷服务</p>
      </div>
    </div>
    
    <el-row :gutter="16">
      <el-col :span="6">
        <div class="stat-card glass">
          <div class="stat-icon patients">
            <i class="fa-solid fa-users"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.patients }}</div>
            <div class="stat-label">患者总数</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card glass">
          <div class="stat-icon doctors">
            <i class="fa-solid fa-stethoscope"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.doctors }}</div>
            <div class="stat-label">医生总数</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card glass">
          <div class="stat-icon departments">
            <i class="fa-solid fa-building"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.departments }}</div>
            <div class="stat-label">科室总数</div>
          </div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card glass">
          <div class="stat-icon appointments">
            <i class="fa-solid fa-calendar-check"></i>
          </div>
          <div class="stat-info">
            <div class="stat-value">{{ stats.appointments }}</div>
            <div class="stat-label">预约总数</div>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: 'AdminHome',
  data() {
    return {
      stats: {
        patients: 1258,
        doctors: 86,
        departments: 8,
        appointments: 3560
      }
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

.stat-icon.patients {
  background: linear-gradient(135deg, #667eea 0%, #5a6fd6 100%);
}

.stat-icon.doctors {
  background: linear-gradient(135deg, #20c997 0%, #17a885 100%);
}

.stat-icon.departments {
  background: linear-gradient(135deg, #17a2b8 0%, #138496 100%);
}

.stat-icon.appointments {
  background: linear-gradient(135deg, #ffc107 0%, #e0a800 100%);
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
</style>