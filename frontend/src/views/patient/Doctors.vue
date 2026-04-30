<template>
  <div class="doctors">
    <el-card>
      <div class="card-header">
        <h3>{{ departmentName }} - 医生列表</h3>
        <el-button type="primary" @click="goBack">返回科室列表</el-button>
      </div>
      
      <div v-if="doctors.length > 0">
        <el-row :gutter="20">
          <el-col :span="8" v-for="doctor in doctors" :key="doctor.id">
            <div class="doctor-card">
              <div class="doctor-header">
                <div class="doctor-avatar">
                <i class="fa-solid fa-user"></i>
              </div>
                <div class="doctor-basic">
                  <div class="doctor-name">{{ doctor.name }}</div>
                  <div class="doctor-title">{{ doctor.title }}</div>
                </div>
              </div>
              <div class="doctor-info">
                <div class="info-item">
                  <span class="label">专长：</span>
                  <span class="value">{{ doctor.specialty }}</span>
                </div>
                <div class="info-item">
                  <span class="label">性别：</span>
                  <span class="value">{{ doctor.gender }}</span>
                </div>
                <div class="info-item">
                  <span class="label">年龄：</span>
                  <span class="value">{{ doctor.age }}岁</span>
                </div>
              </div>
              <el-button type="primary" @click="goToSchedule(doctor.id)">查看排班</el-button>
            </div>
          </el-col>
        </el-row>
      </div>
      <div v-else class="empty">
        <i class="fa-solid fa-user"></i>
        <p>暂无医生信息</p>
      </div>
    </el-card>
  </div>
</template>

<script>
import { doctorAPI, departmentAPI } from '../../api'

export default {
  name: 'PatientDoctors',
  data() {
    return {
      doctors: [],
      departmentName: ''
    }
  },
  async created() {
    await this.loadData()
  },
  methods: {
    async loadData() {
      const departmentId = this.$route.params.departmentId
      try {
        this.doctors = await doctorAPI.getByDepartment(departmentId)
        const dept = await departmentAPI.getById(departmentId)
        this.departmentName = dept.name
      } catch (e) {
        this.$message.error('加载医生列表失败')
      }
    },
    goBack() {
      this.$router.push('/patient/departments')
    },
    goToSchedule(doctorId) {
      this.$router.push(`/patient/schedule/${doctorId}`)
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

.doctor-card {
  background: #f8f9fa;
  border-radius: 10px;
  padding: 20px;
  margin-bottom: 20px;
}

.doctor-header {
  display: flex;
  align-items: center;
  margin-bottom: 15px;
}

.doctor-avatar {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  margin-right: 15px;
  font-size: 28px;
  color: white;
}

.doctor-name {
  font-size: 18px;
  font-weight: bold;
  color: #333;
}

.doctor-title {
  font-size: 14px;
  color: #667eea;
}

.doctor-info {
  margin-bottom: 15px;
}

.info-item {
  display: flex;
  margin-bottom: 8px;
}

.info-item .label {
  font-size: 13px;
  color: #999;
  width: 60px;
}

.info-item .value {
  font-size: 13px;
  color: #333;
}

.empty {
  text-align: center;
  padding: 40px;
  color: #999;
}

.empty i {
  font-size: 48px;
  margin-bottom: 15px;
}
</style>