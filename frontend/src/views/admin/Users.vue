<template>
  <div class="users">
    <el-card>
      <div class="card-header">
        <h3>患者管理</h3>
        <el-button type="primary" @click="showAddDialog = true">添加患者</el-button>
      </div>
      
      <el-table :data="users" border>
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="username" label="用户名" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="gender" label="性别" />
        <el-table-column prop="age" label="年龄" />
        <el-table-column prop="createdAt" label="创建时间" />
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="primary" size="small" @click="editUser(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="deleteUser(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog title="添加患者" :visible.sync="showAddDialog" width="400px">
      <el-form :model="userForm" ref="userForm" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="userForm.username" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input type="password" v-model="userForm.password" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="userForm.name" />
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="userForm.gender">
            <el-option label="男" value="男" />
            <el-option label="女" value="女" />
          </el-select>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input v-model="userForm.age" type="number" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="userForm.phone" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="saveUser">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { userAPI } from '../../api'

export default {
  name: 'AdminUsers',
  data() {
    return {
      users: [],
      showAddDialog: false,
      userForm: {
        username: '',
        password: '',
        name: '',
        gender: '',
        age: '',
        phone: ''
      }
    }
  },
  async created() {
    await this.loadUsers()
  },
  methods: {
    async loadUsers() {
      try {
        this.users = await userAPI.getAll()
      } catch (e) {
        this.$message.error('加载患者列表失败')
      }
    },
    editUser(user) {
      this.userForm = { ...user }
      this.showAddDialog = true
    },
    async saveUser() {
      try {
        if (this.userForm.id) {
          await userAPI.update(this.userForm.id, this.userForm)
        } else {
          await userAPI.register(this.userForm)
        }
        this.$message.success('操作成功')
        this.showAddDialog = false
        this.userForm = { username: '', password: '', name: '', gender: '', age: '', phone: '' }
        await this.loadUsers()
      } catch (e) {
        this.$message.error('操作失败')
      }
    },
    async deleteUser(id) {
      this.$confirm('确定要删除该患者吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async () => {
        try {
          await userAPI.delete(id)
          this.$message.success('删除成功')
          await this.loadUsers()
        } catch (e) {
          this.$message.error('删除失败')
        }
      })
    }
  }
}
</script>

<style scoped>
.users {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
</style>