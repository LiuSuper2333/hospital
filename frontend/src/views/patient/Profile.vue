<template>
  <div class="profile">
    <el-card>
      <h3>个人信息</h3>
      
      <el-form :model="form" ref="form" label-width="120px">
        <el-form-item label="用户名">
          <el-input v-model="form.username" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="form.gender">
            <el-option label="男" value="男" />
            <el-option label="女" value="女" />
          </el-select>
        </el-form-item>
        <el-form-item label="出生日期">
          <el-date-picker
            v-model="form.birthDate"
            type="date"
            placeholder="选择出生日期"
            value-format="yyyy-MM-dd"
            :picker-options="pickerOptions"
          />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="form.phone" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" />
        </el-form-item>
        <el-form-item label="身份证号">
          <el-input v-model="form.idCard" />
        </el-form-item>
        <el-form-item label="地址">
          <el-input v-model="form.address" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="updateProfile">保存修改</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    
    <el-card style="margin-top: 20px;">
      <h3>修改密码</h3>
      
      <el-form :model="pwdForm" ref="pwdForm" label-width="120px">
        <el-form-item label="原密码">
          <el-input type="password" v-model="pwdForm.oldPassword" />
        </el-form-item>
        <el-form-item label="新密码">
          <el-input type="password" v-model="pwdForm.newPassword" />
        </el-form-item>
        <el-form-item label="确认密码">
          <el-input type="password" v-model="pwdForm.confirmPassword" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="changePassword">修改密码</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import { userAPI } from '../../api'

export default {
  name: 'PatientProfile',
  data() {
    return {
      form: {
        username: '',
        name: '',
        gender: '',
        age: '',
        birthDate: '',
        phone: '',
        email: '',
        idCard: '',
        address: ''
      },
      pickerOptions: {
        disabledDate(time) {
          return time.getTime() > Date.now()
        }
      },
      pwdForm: {
        oldPassword: '',
        newPassword: '',
        confirmPassword: ''
      }
    }
  },
  async created() {
    await this.loadProfile()
  },
  methods: {
    async loadProfile() {
      const user = JSON.parse(localStorage.getItem('user'))
      try {
        const data = await userAPI.getById(user.id)
        this.form = {
          username: data.username,
          name: data.name,
          gender: data.gender,
          age: data.age,
          birthDate: data.birthDate || '',
          phone: data.phone,
          email: data.email || '',
          idCard: data.idCard || '',
          address: data.address || ''
        }
      } catch (e) {
        this.$message.error('加载个人信息失败')
      }
    },
    async updateProfile() {
      const user = JSON.parse(localStorage.getItem('user'))
      try {
        const updatedUser = await userAPI.update(user.id, this.form)
        this.$message.success('修改成功')
        // 更新成功后同步更新localStorage中的用户信息
        const currentUser = JSON.parse(localStorage.getItem('user'))
        currentUser.name = updatedUser.name
        localStorage.setItem('user', JSON.stringify(currentUser))
        // 触发storage事件，通知其他组件更新
        window.dispatchEvent(new StorageEvent('storage', {
          key: 'user',
          newValue: JSON.stringify(currentUser)
        }))
        // 更新成功后重新加载个人信息
        await this.loadProfile()
      } catch (e) {
        console.error('修改失败:', e)
        const errorMsg = e.response?.data?.message || e.message || '修改失败'
        this.$message.error(errorMsg)
      }
    },
    async changePassword() {
      if (this.pwdForm.newPassword !== this.pwdForm.confirmPassword) {
        this.$message.error('两次输入的密码不一致')
        return
      }
      
      const user = JSON.parse(localStorage.getItem('user'))
      try {
        await userAPI.update(user.id, {
          ...this.form,
          password: this.pwdForm.newPassword
        })
        this.$message.success('密码修改成功')
        this.pwdForm = { oldPassword: '', newPassword: '', confirmPassword: '' }
      } catch (e) {
        this.$message.error('密码修改失败')
      }
    }
  }
}
</script>

<style scoped>
.profile {
  padding: 20px;
}
</style>