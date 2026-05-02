<template>
  <el-container style="height: 100vh;">
    <el-header class="header glass">
      <div class="logo">
        <i class="fa-solid fa-hospital"></i>
        <span class="title-font">医院挂号预约系统</span>
      </div>
      <div class="user-info">
        <span class="welcome-text">欢迎, {{ user.name }} (管理员)</span>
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
          <el-menu-item index="/admin/home">
            <i class="fa-solid fa-home"></i>
            <span>首页</span>
          </el-menu-item>
          <el-submenu index="users">
            <template slot="title">
              <i class="fa-solid fa-users"></i>
              <span>用户管理</span>
            </template>
            <el-menu-item index="/admin/users">患者管理</el-menu-item>
            <el-menu-item index="/admin/doctors">医生管理</el-menu-item>
          </el-submenu>
          <el-menu-item index="/admin/departments">
            <i class="fa-solid fa-building"></i>
            <span>科室管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/schedules">
            <i class="fa-solid fa-calendar-days"></i>
            <span>排班管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/appointments">
            <i class="fa-solid fa-file-text"></i>
            <span>预约管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/statistics">
            <i class="fa-solid fa-bar-chart"></i>
            <span>数据统计</span>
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
        <div class="notice-actions">
          <el-button type="primary" size="small" @click="addNotice">添加公告</el-button>
        </div>
        <div v-for="notice in notices" :key="notice.id" class="notice-item">
          <div class="notice-header">
            <span class="notice-title">{{ notice.title }}</span>
            <span class="notice-date">{{ notice.date }}</span>
            <div class="notice-ops">
              <el-button type="text" size="small" @click="editNotice(notice)">编辑</el-button>
              <el-button type="text" size="small" @click="deleteNotice(notice.id)">删除</el-button>
            </div>
          </div>
          <div class="notice-body">{{ notice.content }}</div>
        </div>
      </div>
    </el-dialog>
    
    <!-- 编辑公告弹窗 -->
    <el-dialog :title="noticeForm.id ? '编辑公告' : '添加公告'" :visible.sync="showEditDialog" width="500px">
      <el-form :model="noticeForm" ref="noticeFormRef" label-width="80px" :rules="noticeRules">
        <el-form-item label="标题" prop="title">
          <el-input v-model="noticeForm.title" placeholder="请输入公告标题" />
        </el-form-item>
        <el-form-item label="日期" prop="date">
          <el-date-picker v-model="noticeForm.date" type="date" value-format="yyyy-MM-dd" placeholder="选择日期" />
        </el-form-item>
        <el-form-item label="内容" prop="content">
          <el-input type="textarea" v-model="noticeForm.content" rows="5" placeholder="请输入公告内容" />
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="showEditDialog = false">取消</el-button>
        <el-button type="primary" @click="saveNotice">保存</el-button>
      </div>
    </el-dialog>
  </el-container>
</template>

<script>
export default {
  name: 'AdminLayout',
  data() {
    return {
      user: JSON.parse(localStorage.getItem('user') || '{}'),
      activeMenu: '',
      isDark: false,
      showNotice: false,
      showEditDialog: false,
      noticeForm: {
        id: null,
        title: '',
        date: '',
        content: ''
      },
      noticeRules: {
        title: [
          { required: true, message: '请输入公告标题', trigger: 'blur' }
        ],
        date: [
          { required: true, message: '请选择日期', trigger: 'change' }
        ],
        content: [
          { required: true, message: '请输入公告内容', trigger: 'blur' }
        ]
      },
      notices: [
        {
          id: 1,
          title: '五一劳动节假期安排',
          date: '2025-04-30',
          content: '根据国务院办公厅关于2025年部分节假日安排的通知，结合我院实际情况，2025年五一劳动节假期安排如下：5月1日至5月5日放假调休，共5天。5月6日（星期二）正常上班。请各部门提前做好值班安排。'
        },
        {
          id: 2,
          title: '新科室开诊通知',
          date: '2025-04-28',
          content: '我院新成立的心血管内科将于2025年5月1日正式开诊。请相关部门做好科室宣传和设备调试工作，确保开诊顺利进行。'
        },
        {
          id: 3,
          title: '门诊挂号时间调整',
          date: '2025-04-25',
          content: '为了更好地服务患者，我院自2025年5月1日起，门诊挂号时间调整为：周一至周五 7:30-17:30，周六至周日 8:00-16:00。请信息科配合完成系统时间设置更新。'
        },
        {
          id: 4,
          title: '系统安全检查通知',
          date: '2025-04-20',
          content: '为保障信息系统安全稳定运行，我院将于2025年4月25日进行全院信息系统安全检查。请各科室配合做好相关准备工作。'
        },
        {
          id: 5,
          title: '医院年度考核工作启动',
          date: '2025-04-15',
          content: '2025年度医院绩效考核工作已正式启动，请各部门负责人认真组织，确保考核工作公平公正公开进行。考核截止日期：2025年5月31日。'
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
    },
    addNotice() {
      this.noticeForm = { id: null, title: '', date: new Date().toISOString().split('T')[0], content: '' }
      this.showEditDialog = true
    },
    editNotice(notice) {
      this.noticeForm = { ...notice }
      this.showEditDialog = true
    },
    saveNotice() {
      this.$refs.noticeFormRef.validate((valid) => {
        if (valid) {
          if (this.noticeForm.id) {
            const index = this.notices.findIndex(n => n.id === this.noticeForm.id)
            if (index !== -1) {
              this.notices[index] = { ...this.noticeForm }
            }
          } else {
            this.noticeForm.id = Date.now()
            this.notices.unshift({ ...this.noticeForm })
          }
          this.showEditDialog = false
          this.$message.success('保存成功')
        }
      })
    },
    deleteNotice(id) {
      this.$confirm('确定要删除该公告吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(() => {
        this.notices = this.notices.filter(n => n.id !== id)
        this.$message.success('删除成功')
      })
    }
  }
}
</script>

<!-- ========== 样式1：带 scoped，控制当前组件 ========== -->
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

/* 一级菜单项 - 白色字体 */
.menu > .el-menu-item {
  margin: var(--spacing-xs) var(--spacing-sm);
  border-radius: var(--radius-md);
  color: #E8E8E8;
}

.menu > .el-menu-item:hover {
  background: rgba(21, 185, 170, 0.3);
  color: #ffffff;
}

.menu > .el-menu-item.is-active {
  background: linear-gradient(135deg, #15B9AA 0%, #0D8A80 100%);
  color: white;
}

/* 一级菜单submenu标题 - 白色字体 */
.menu .el-submenu__title {
  margin: var(--spacing-xs) var(--spacing-sm);
  border-radius: var(--radius-md);
  color: #ffffff;
}

.menu .el-submenu__title:hover {
  background: rgba(21, 185, 170, 0.3);
  color: #ffffff;
}

.main {
  padding: var(--spacing-md);
  background: var(--bg-light);
}

.dark-mode .main {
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

.notice-actions {
  width: 100%;
  max-width: 700px;
  margin-bottom: var(--spacing-md);
  text-align: left;
}

.notice-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-sm);
  padding-bottom: var(--spacing-sm);
  border-bottom: 1px solid rgba(0, 0, 0, 0.1);
}

.notice-ops {
  display: flex;
  gap: 10px;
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

.dark-mode .notice-item {
  background: var(--glass-bg-dark);
}

.dark-mode .notice-title {
  color: var(--primary-light);
}

.dark-mode .notice-body {
  color: var(--text-dark);
}
</style>

<!-- ========== 样式2：无 scoped，专门控制子菜单字体为黑色 ========== -->
<style>
/* 
 * 需求：子菜单（患者管理、医生管理）字体为黑色
 * 使用全局样式 + !important 确保覆盖 Element UI 默认样式
 */
.aside .el-submenu .el-menu-item {
  color: #333333 !important;
  background-color: #ffffff !important;
}

.aside .el-submenu .el-menu-item:hover {
  background-color: rgba(21, 185, 170, 0.1) !important;
  color: #000000 !important;
}

.aside .el-submenu .el-menu-item.is-active {
  background: linear-gradient(135deg, #15B9AA 0%, #0D8A80 100%) !important;
  color: white !important;
}
</style>