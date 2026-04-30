<template>
  <div class="departments">
    <el-card>
      <h3>科室列表</h3>
      <div class="dept-grid">
        <div class="dept-card" v-for="dept in departments" :key="dept.id" @click="goToDoctors(dept.id)">
          <div class="dept-icon">
            <i :class="getDeptIcon(dept.name)"></i>
          </div>
          <div class="dept-info">
            <div class="dept-name">{{ dept.name }}</div>
            <div class="dept-desc">{{ dept.description }}</div>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<script>
import { departmentAPI } from '../../api'

export default {
  name: 'PatientDepartments',
  data() {
    return {
      departments: []
    }
  },
  async created() {
    await this.loadDepartments()
  },
  methods: {
    async loadDepartments() {
      try {
        this.departments = await departmentAPI.getAll()
      } catch (e) {
        this.$message.error('加载科室列表失败')
      }
    },
    goToDoctors(departmentId) {
      this.$router.push(`/patient/doctors/${departmentId}`)
    },
    getDeptIcon(name) {
      const iconMap = {
        '内科': 'el-icon-user-solid',
        '外科': 'el-icon-s-tools',
        '妇产科': 'el-icon-user',
        '儿科': 'el-icon-user',
        '眼科': 'el-icon-view',
        '耳鼻喉科': 'el-icon-microphone',
        '口腔科': 'el-icon-s-data',
        '皮肤科': 'el-icon-sunny',
        '骨科': 'el-icon-document',
        '神经科': 'el-icon-lamp',
        '急诊科': 'el-icon-warning',
        '肿瘤科': 'el-icon-cpu',
        '康复科': 'el-icon-refresh',
        '放射科': 'el-icon-sync',
        '检验科': 'el-icon-setting',
        '麻醉科': 'el-icon-moon',
        '药剂科': 'el-icon-suitcase',
        '手术室': 'el-icon-ambulance',
        '住院部': 'el-icon-building'
      }
      return iconMap[name] || 'el-icon-office-building'
    }
  }
}
</script>

<style scoped>
.departments {
  padding: var(--spacing-md);
}

.dept-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.dept-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: var(--spacing-md);
  border-radius: var(--radius-lg);
  background: var(--glass-bg);
  backdrop-filter: var(--glass-blur);
  border: 1px solid var(--glass-border);
  cursor: pointer;
  transition: all 0.3s;
  min-width: 180px;
}

.dept-card:hover {
  transform: translateY(-2px);
  box-shadow: var(--glass-shadow);
}

.dark-mode & .dept-card {
  background: var(--glass-bg-dark);
}

.dept-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  margin-bottom: var(--spacing-sm);
}

.dept-icon i {
  color: #15B9AA;
  font-size: 48px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
}

.dept-info {
  text-align: center;
}

.dept-name {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-primary);
  margin-bottom: var(--spacing-xs);
}

.dark-mode & .dept-name {
  color: var(--text-dark);
}

.dept-desc {
  font-size: 13px;
  color: var(--text-secondary);
  line-height: 1.5;
}
</style>