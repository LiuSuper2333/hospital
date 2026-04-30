<template>
  <el-container style="height: 100vh;">
    <el-header class="header glass">
      <div class="logo">
        <i class="fa-solid fa-hospital"></i>
        <span class="title-font">医院挂号预约系统</span>
      </div>
      <div class="user-info">
        <span class="welcome-text">欢迎, {{ user.name }} ({{ user.title }})</span>
        <el-button type="text" @click="showNotice = true" class="notice-btn">
          <i class="el-icon-bell"></i>
        </el-button>
        <el-button type="text" @click="toggleDarkMode" class="mode-btn">
          <i :class="isDark ? 'fa-solid fa-sun' : 'fa-solid fa-moon'"></i>
        </el-button>
        <el-button type="text" @click="logout" class="logout-btn">退出登录</el-button>
      </div>
    </el-header>
    
    <el-container>
      <el-aside width="220px" class="aside glass">
        <el-menu :default-active="activeMenu" class="menu" @select="handleMenuSelect">
          <el-menu-item index="/doctor/home">
            <i class="fa-solid fa-home"></i>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/doctor/schedule">
            <i class="fa-solid fa-calendar-days"></i>
            <span>我的排班</span>
          </el-menu-item>
          <el-menu-item index="/doctor/appointments">
            <i class="fa-solid fa-users"></i>
            <span>今日预约</span>
          </el-menu-item>
          <el-menu-item index="/doctor/records">
            <i class="fa-solid fa-file-text"></i>
            <span>病历管理</span>
          </el-menu-item>
          <el-menu-item index="/doctor/profile">
            <i class="fa-solid fa-user"></i>
            <span>个人中心</span>
          </el-menu-item>
        </el-menu>
      </el-aside>
      
      <el-main class="main">
        <router-view />
      </el-main>
    </el-container>
    
    <!-- 公告弹窗 -->
    <el-dialog 
      title="医院公告" 
      :visible.sync="showNotice" 
      width="90%" 
      class="notice-dialog"
      :modal="true"
      :close-on-click-modal="true"
    >
      <div class="notice-content">
        <div v-for="notice in notices" :key="notice.id" class="notice-item">
          <div class="notice-header">
            <span class="notice-title">{{ notice.title }}</span>
            <span class="notice-date">{{ notice.date }}</span>
          </div>
          <div class="notice-body">{{ notice.content }}</div>
        </div>
      </div>
    </el-dialog>
  </el-container>
</template>

<script>
export default {
  name: 'DoctorLayout',
  data() {
    return {
      user: JSON.parse(localStorage.getItem('user') || '{}'),
      activeMenu: '',
      isDark: false,
      showNotice: false,
      notices: [
        {
          id: 1,
          title: '五一劳动节假期安排',
          date: '2025-04-30',
          content: '根据国务院办公厅关于2025年部分节假日安排的通知，结合我院实际情况，2025年五一劳动节假期安排如下：5月1日至5月5日放假调休，共5天。5月6日（星期二）正常上班。请各位医生提前安排好排班计划，感谢您的理解与支持！'
        },
        {
          id: 2,
          title: '新科室开诊通知',
          date: '2025-04-28',
          content: '我院新成立的心血管内科将于2025年5月1日正式开诊。科室拥有先进的诊疗设备和专业的医疗团队，欢迎相关专业医生积极参与科室建设。'
        },
        {
          id: 3,
          title: '门诊挂号时间调整',
          date: '2025-04-25',
          content: '为了更好地服务患者，我院自2025年5月1日起，门诊挂号时间调整为：周一至周五 7:30-17:30，周六至周日 8:00-16:00。请各位医生根据新的挂号时间安排出诊计划。'
        },
        {
          id: 4,
          title: '医师培训通知',
          date: '2025-04-20',
          content: '我院将于2025年5月10日举办"医疗质量与安全"专题培训，全体医师务必参加。培训地点：医院学术报告厅，时间：上午9:00-11:30。'
        },
        {
          id: 5,
          title: '病历管理系统升级',
          date: '2025-04-15',
          content: '我院电子病历管理系统将于2025年5月8日进行升级维护，维护时间为凌晨00:00-04:00。期间将无法访问病历系统，请各位医生提前做好相关工作安排。'
        }
      ]
    }
  },
  created() {
    this.activeMenu = this.$route.path
    this.isDark = localStorage.getItem('darkMode') === 'true'
    if (this.isDark) {
      document.body.classList.add('dark-mode')
    }
  },
  watch: {
    $route(to) {
      this.activeMenu = to.path
    }
  },
  methods: {
    handleMenuSelect(index) {
      if (this.$route.path !== index) {
        this.$router.push(index)
      }
    },
    logout() {
      localStorage.removeItem('user')
      this.$router.push('/')
    },
    toggleDarkMode() {
      this.isDark = !this.isDark
      localStorage.setItem('darkMode', this.isDark)
      if (this.isDark) {
        document.body.classList.add('dark-mode')
      } else {
        document.body.classList.remove('dark-mode')
      }
    }
  }
}
</script>

<style scoped>
.header {
  background: rgba(21, 185, 170, 0.9);
  color: white;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 var(--spacing-md);
  border-radius: 0;
  border-bottom: 1px solid rgba(255, 255, 255, 0.2);
}

.logo {
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: 600;
}

.logo i {
  margin-right: var(--spacing-sm);
  font-size: 24px;
}

.user-info {
  display: flex;
  align-items: center;
  gap: var(--spacing-sm);
}

.user-info span {
  font-size: 14px;
}

.mode-btn {
  font-size: 18px;
}

.notice-btn {
  font-size: 18px;
  color: white !important;
}

.notice-btn:hover {
  background: rgba(255, 255, 255, 0.2) !important;
  color: white !important;
}

.welcome-text {
  color: white;
}

.logout-btn {
  color: white !important;
}

.aside {
  background: rgba(44, 62, 80, 0.8);
  border-right: none;
}

.menu {
  height: 100%;
  border-right: none;
  background: transparent;
}

.menu .el-menu-item {
  margin: var(--spacing-xs) var(--spacing-sm);
  border-radius: var(--radius-md);
  color: #E8E8E8;
}

.menu .el-menu-item:hover {
  background: rgba(21, 185, 170, 0.3);
}

.menu .el-menu-item.is-active {
  background: linear-gradient(135deg, #15B9AA 0%, #0D8A80 100%);
  color: white;
}

.main {
  padding: var(--spacing-md);
  background: var(--bg-light);
}

.dark-mode & .main {
  background: var(--bg-dark);
}

/* 公告弹窗样式 */
.notice-dialog {
  width: 60% !important;
  height: 70vh !important;
  position: absolute !important;
  top: 50% !important;
  left: 50% !important;
  transform: translate(-50%, -50%) !important;
  margin: 0 !important;
}

::v-deep .notice-dialog + .el-dialog__wrapper {
  display: flex;
  align-items: center;
  justify-content: center;
}

.notice-dialog .el-dialog__body {
  padding: var(--spacing-md);
  height: calc(70vh - 120px);
  display: flex;
  align-items: center;
  justify-content: center;
}

.notice-content {
  width: 100%;
  max-width: 800px;
  max-height: 100%;
  overflow-y: auto;
  padding: var(--spacing-lg);
  display: flex;
  flex-direction: column;
  align-items: center;
}

.notice-item {
  width: 100%;
  max-width: 700px;
  background: var(--glass-bg);
  border-radius: var(--radius-md);
  padding: var(--spacing-lg);
  margin-bottom: var(--spacing-md);
  box-shadow: var(--glass-shadow);
}

.notice-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-sm);
  padding-bottom: var(--spacing-sm);
  border-bottom: 1px solid rgba(0, 0, 0, 0.1);
}

.notice-title {
  font-weight: bold;
  font-size: 16px;
  color: var(--text-primary);
}

.notice-date {
  font-size: 12px;
  color: var(--text-secondary);
}

.notice-body {
  font-size: 14px;
  color: var(--text-primary);
  line-height: 1.6;
  text-align: justify;
}

.dark-mode & .notice-item {
  background: var(--glass-bg-dark);
}

.notice-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-sm);
}

.notice-title {
  font-size: 16px;
  font-weight: 600;
  color: var(--primary-color);
}

.dark-mode & .notice-title {
  color: var(--primary-light);
}

.notice-date {
  font-size: 12px;
  color: var(--text-secondary);
}

.notice-body {
  font-size: 14px;
  color: var(--text-primary);
  line-height: 1.8;
}

.dark-mode & .notice-body {
  color: var(--text-dark);
}
</style>