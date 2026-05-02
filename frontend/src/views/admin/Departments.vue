<template>
  <div class="departments">
    <el-card>
      <div class="card-header">
        <h3>科室管理</h3>
        <el-button type="primary" @click="showAddDialog = true">添加科室</el-button>
      </div>
      
      <el-table :data="departments" border>
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="name" label="科室名称" />
        <el-table-column prop="description" label="科室描述" />
        <el-table-column prop="status" label="状态">
          <template slot-scope="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="创建时间" />
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="primary" size="small" @click="editDepartment(scope.row)">编辑</el-button>
            <el-button type="danger" size="small" @click="deleteDepartment(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog :title="deptForm.id ? '编辑科室' : '添加科室'" :visible.sync="showAddDialog" width="400px">
      <el-form :model="deptForm" ref="deptForm" label-width="80px" :rules="rules">
        <el-form-item label="科室名称" prop="name">
          <el-input v-model="deptForm.name" placeholder="请输入科室名称" />
        </el-form-item>
        <el-form-item label="科室描述">
          <el-input type="textarea" v-model="deptForm.description" rows="3" placeholder="请输入科室描述" />
        </el-form-item>
        <el-form-item label="状态">
          <el-select v-model="deptForm.status">
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showAddDialog = false">取消</el-button>
        <el-button type="primary" @click="saveDepartment">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { departmentAPI } from '../../api'

export default {
  name: 'AdminDepartments',
  data() {
    return {
      departments: [],
      showAddDialog: false,
      deptForm: {
        id: null,
        name: '',
        description: '',
        status: 1
      },
      rules: {
        name: [
          { required: true, message: '请输入科室名称', trigger: 'blur' }
        ]
      }
    }
  },
  async created() {
    await this.loadDepartments()
  },
  methods: {
    async loadDepartments() {
      try {
        const data = await departmentAPI.getAll()
        this.departments = data.map(d => ({
          ...d,
          createdAt: this.formatDateTime(d.createdAt)
        }))
      } catch (e) {
        this.$message.error('加载科室列表失败')
      }
    },
    formatDateTime(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return `${date.getFullYear()}年${date.getMonth() + 1}月${date.getDate()}日 ${String(date.getHours()).padStart(2, '0')}:${String(date.getMinutes()).padStart(2, '0')}`
    },
    editDepartment(dept) {
      this.deptForm = { ...dept }
      this.showAddDialog = true
    },
    async saveDepartment() {
      this.$refs.deptForm.validate(async (valid) => {
        if (valid) {
          try {
            if (this.deptForm.id) {
              await departmentAPI.update(this.deptForm.id, this.deptForm)
            } else {
              await departmentAPI.create(this.deptForm)
            }
            this.$message.success('操作成功')
            this.showAddDialog = false
            this.deptForm = { id: null, name: '', description: '', status: 1 }
            await this.loadDepartments()
          } catch (e) {
            this.$message.error('操作失败')
          }
        }
      })
    },
    async deleteDepartment(id) {
      this.$confirm('确定要删除该科室吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async () => {
        try {
          await departmentAPI.delete(id)
          this.$message.success('删除成功')
          await this.loadDepartments()
        } catch (e) {
          this.$message.error('删除失败')
        }
      })
    }
  }
}
</script>

<style scoped>
.departments {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
</style>