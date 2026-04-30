<template>
  <div class="doctors">
    <el-card>
      <div class="card-header">
        <h3>医生管理</h3>
        <el-button type="primary" @click="showAddDialog = true">添加医生</el-button>
      </div>
      
      <el-table :data="doctors" border>
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="username" label="用户名" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="title" label="职称" />
        <el-table-column prop="departmentName" label="所属科室" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="primary" size="small" @click="editDoctor(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="deleteDoctor(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog title="添加医生" :visible.sync="showAddDialog" width="450px">
      <el-form :model="doctorForm" ref="doctorForm" label-width="80px">
        <el-form-item label="用户名">
          <el-input v-model="doctorForm.username" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input type="password" v-model="doctorForm.password" />
        </el-form-item>
        <el-form-item label="姓名">
          <el-input v-model="doctorForm.name" />
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="doctorForm.gender">
            <el-option label="男" value="男" />
            <el-option label="女" value="女" />
          </el-select>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input v-model="doctorForm.age" type="number" />
        </el-form-item>
        <el-form-item label="职称">
          <el-select v-model="doctorForm.title">
            <el-option label="主任医师" value="主任医师" />
            <el-option label="副主任医师" value="副主任医师" />
            <el-option label="主治医师" value="主治医师" />
            <el-option label="住院医师" value="住院医师" />
          </el-select>
        </el-form-item>
        <el-form-item label="专长">
          <el-input v-model="doctorForm.specialty" />
        </el-form-item>
        <el-form-item label="所属科室">
          <el-select v-model="doctorForm.departmentId">
            <el-option v-for="dept in departments" :key="dept.id" :label="dept.name" :value="dept.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="doctorForm.phone" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="saveDoctor">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { doctorAPI, departmentAPI } from '../../api'

export default {
  name: 'AdminDoctors',
  data() {
    return {
      doctors: [],
      departments: [],
      showAddDialog: false,
      doctorForm: {
        username: '',
        password: '',
        name: '',
        gender: '',
        age: '',
        title: '',
        specialty: '',
        departmentId: '',
        phone: '',
        status: 1
      }
    }
  },
  async created() {
    await this.loadData()
  },
  methods: {
    async loadData() {
      await Promise.all([this.loadDoctors(), this.loadDepartments()])
    },
    async loadDoctors() {
      try {
        const data = await doctorAPI.getAll()
        this.doctors = data.map(d => ({
          ...d,
          departmentName: this.getDepartmentName(d.departmentId)
        }))
      } catch (e) {
        this.$message.error('加载医生列表失败')
      }
    },
    async loadDepartments() {
      try {
        this.departments = await departmentAPI.getAll()
      } catch (e) {
        this.$message.error('加载科室列表失败')
      }
    },
    getDepartmentName(id) {
      const dept = this.departments.find(d => d.id === id)
      return dept?.name || '未分配'
    },
    editDoctor(doctor) {
      this.doctorForm = { ...doctor }
      this.showAddDialog = true
    },
    async saveDoctor() {
      try {
        if (this.doctorForm.id) {
          await doctorAPI.update(this.doctorForm.id, this.doctorForm)
        } else {
          await doctorAPI.create(this.doctorForm)
        }
        this.$message.success('操作成功')
        this.showAddDialog = false
        this.doctorForm = { username: '', password: '', name: '', gender: '', age: '', title: '', specialty: '', departmentId: '', phone: '', status: 1 }
        await this.loadData()
      } catch (e) {
        this.$message.error('操作失败')
      }
    },
    async deleteDoctor(id) {
      this.$confirm('确定要删除该医生吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async () => {
        try {
          await doctorAPI.delete(id)
          this.$message.success('删除成功')
          await this.loadDoctors()
        } catch (e) {
          this.$message.error('删除失败')
        }
      })
    }
  }
}
</script>

<style scoped>
.doctors {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
</style>