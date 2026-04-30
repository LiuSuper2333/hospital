<template>
  <div class="login-container">
    <div class="login-box glass">
      <div class="logo">
        <i class="fa-solid fa-hospital"></i>
        <h1 class="title-font">医院挂号预约系统</h1>
      </div>
      
      <el-tabs v-model="activeTab" type="border-card">
        <el-tab-pane label="患者登录" name="patient">
          <el-form :model="patientForm" ref="patientForm" label-width="80px">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="patientForm.username" placeholder="请输入用户名" />
            </el-form-item>
            <el-form-item label="密码" prop="password">
              <el-input type="password" v-model="patientForm.password" placeholder="请输入密码" show-password />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="patientLogin" style="width: 100%;">登录</el-button>
            </el-form-item>
            <el-form-item>
              <el-button type="text" @click="showRegister = true">注册账号</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
        
        <el-tab-pane label="医生登录" name="doctor">
          <el-form :model="doctorForm" ref="doctorForm" label-width="80px">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="doctorForm.username" placeholder="请输入用户名" />
            </el-form-item>
            <el-form-item label="密码" prop="password">
              <el-input type="password" v-model="doctorForm.password" placeholder="请输入密码" show-password />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="doctorLogin" style="width: 100%;">登录</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
        
        <el-tab-pane label="管理员登录" name="admin">
          <el-form :model="adminForm" ref="adminForm" label-width="80px">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="adminForm.username" placeholder="请输入用户名" />
            </el-form-item>
            <el-form-item label="密码" prop="password">
              <el-input type="password" v-model="adminForm.password" placeholder="请输入密码" show-password />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="adminLogin" style="width: 100%;">登录</el-button>
            </el-form-item>
          </el-form>
        </el-tab-pane>
      </el-tabs>
    </div>
    
    <el-dialog title="患者注册" :visible.sync="showRegister" width="400px">
      <el-form :model="registerForm" ref="registerForm" label-width="80px">
        <el-form-item label="用户名" prop="username">
          <el-input v-model="registerForm.username" placeholder="请输入用户名" />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input type="password" v-model="registerForm.password" placeholder="请输入密码" />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input v-model="registerForm.name" placeholder="请输入姓名" />
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="registerForm.phone" placeholder="请输入手机号" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showRegister = false">取消</el-button>
        <el-button type="primary" @click="register">注册</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { userAPI, doctorAPI, adminAPI } from '../api'

export default {
  name: 'Login',
  data() {
    return {
      activeTab: 'patient',
      showRegister: false,
      patientForm: { username: '', password: '' },
      doctorForm: { username: '', password: '' },
      adminForm: { username: '', password: '' },
      registerForm: { username: '', password: '', name: '', phone: '' }
    }
  },
  methods: {
    async patientLogin() {
      try {
        const res = await userAPI.login(this.patientForm)
        localStorage.setItem('user', JSON.stringify(res))
        this.$router.push('/patient/home')
      } catch (e) {
        this.$message.error('登录失败: ' + (e.response?.data?.message || e.message))
      }
    },
    async doctorLogin() {
      try {
        const res = await doctorAPI.login(this.doctorForm)
        localStorage.setItem('user', JSON.stringify(res))
        this.$router.push('/doctor/home')
      } catch (e) {
        this.$message.error('登录失败: ' + (e.response?.data?.message || e.message))
      }
    },
    async adminLogin() {
      try {
        const res = await adminAPI.login(this.adminForm)
        localStorage.setItem('user', JSON.stringify(res))
        this.$router.push('/admin/home')
      } catch (e) {
        this.$message.error('登录失败: ' + (e.response?.data?.message || e.message))
      }
    },
    async register() {
      try {
        await userAPI.register(this.registerForm)
        this.$message.success('注册成功')
        this.showRegister = false
        this.registerForm = { username: '', password: '', name: '', phone: '' }
      } catch (e) {
        this.$message.error('注册失败: ' + (e.response?.data?.message || e.message))
      }
    }
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: url('../../public/images/door.jpg') no-repeat center center fixed;
  background-size: cover;
  padding: 16px;
}

.login-box {
  width: 100%;
  max-width: 480px;
  padding: 32px;
}

.logo {
  text-align: center;
  margin-bottom: 24px;
}

.logo i {
  font-size: 56px;
  color: #15B9AA;
  margin-bottom: 16px;
}

.logo h1 {
  font-size: 28px;
  color: #2C3E50;
  margin: 0;
}

.el-tabs {
  margin-top: 8px;
}

.el-tabs__header {
  margin-bottom: 20px;
}

.el-form-item {
  margin-bottom: 20px;
}

.el-button--primary {
  background: linear-gradient(135deg, #15B9AA 0%, #0D8A80 100%);
  border: none;
  border-radius: 16px;
  height: 44px;
  font-size: 16px;
  font-weight: 500;
}

.el-button--primary:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(21, 185, 170, 0.4);
}
</style>