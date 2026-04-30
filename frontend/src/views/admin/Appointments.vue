<template>
  <div class="appointments">
    <el-card>
      <div class="card-header">
        <h3>预约管理</h3>
        <el-button type="primary" @click="exportAppointments">导出预约</el-button>
      </div>
      
      <el-tabs v-model="activeTab" type="border-card">
        <el-tab-pane label="全部" name="all">
          <el-table :data="allAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="patientName" label="患者姓名" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="时段" />
            <el-table-column prop="status" label="状态">
              <template slot-scope="scope">
                <el-tag :type="getStatusType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button v-if="scope.row.status === 0" type="danger" size="small" @click="cancelAppointment(scope.row.id)">取消预约</el-button>
                <span v-else>-</span>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="待就诊" name="pending">
          <el-table :data="pendingAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="patientName" label="患者姓名" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="时段" />
            <el-table-column label="操作">
              <template slot-scope="scope">
                <el-button type="danger" size="small" @click="cancelAppointment(scope.row.id)">取消预约</el-button>
              </template>
            </el-table-column>
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="已就诊" name="completed">
          <el-table :data="completedAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="patientName" label="患者姓名" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="时段" />
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="已取消" name="canceled">
          <el-table :data="canceledAppointments" border>
            <el-table-column prop="id" label="预约编号" />
            <el-table-column prop="patientName" label="患者姓名" />
            <el-table-column prop="doctorName" label="医生" />
            <el-table-column prop="date" label="就诊日期" />
            <el-table-column prop="timeSlot" label="时段" />
          </el-table>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script>
import { appointmentAPI, userAPI, doctorAPI, scheduleAPI } from '../../api'

export default {
  name: 'AdminAppointments',
  data() {
    return {
      activeTab: 'all',
      appointments: [],
      userMap: {},
      doctorMap: {},
      scheduleMap: {}
    }
  },
  async created() {
    await this.loadAppointments()
  },
  computed: {
    allAppointments() {
      return this.formatAppointments(this.appointments)
    },
    pendingAppointments() {
      return this.formatAppointments(this.appointments.filter(a => a.status === 0))
    },
    completedAppointments() {
      return this.formatAppointments(this.appointments.filter(a => a.status === 1))
    },
    canceledAppointments() {
      return this.formatAppointments(this.appointments.filter(a => a.status === 2))
    }
  },
  methods: {
    async loadAppointments() {
      try {
        this.appointments = await appointmentAPI.getAll()
        await this.loadRelatedData()
      } catch (e) {
        this.$message.error('加载预约列表失败')
      }
    },
    async loadRelatedData() {
      const userIds = [...new Set(this.appointments.map(a => a.userId))]
      const doctorIds = [...new Set(this.appointments.map(a => a.doctorId))]
      const scheduleIds = [...new Set(this.appointments.map(a => a.scheduleId))]
      
      for (const id of userIds) {
        try {
          const user = await userAPI.getById(id)
          this.userMap[id] = user
        } catch (e) {}
      }
      
      for (const id of doctorIds) {
        try {
          const doctor = await doctorAPI.getById(id)
          this.doctorMap[id] = doctor
        } catch (e) {}
      }
      
      for (const id of scheduleIds) {
        try {
          const schedule = await scheduleAPI.getById(id)
          this.scheduleMap[id] = schedule
        } catch (e) {}
      }
    },
    formatAppointments(appointments) {
      return appointments.map(a => ({
        ...a,
        patientName: this.userMap[a.userId]?.name || '未知',
        doctorName: this.doctorMap[a.doctorId]?.name || '未知',
        date: this.formatDate(this.scheduleMap[a.scheduleId]?.date),
        timeSlot: this.scheduleMap[a.scheduleId]?.timeSlot || ''
      }))
    },
    formatDate(dateStr) {
      if (!dateStr) return ''
      const date = new Date(dateStr)
      return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`
    },
    getStatusType(status) {
      switch (status) {
        case 0: return 'warning'
        case 1: return 'success'
        case 2: return 'info'
        default: return 'default'
      }
    },
    getStatusText(status) {
      switch (status) {
        case 0: return '待就诊'
        case 1: return '已就诊'
        case 2: return '已取消'
        default: return '未知'
      }
    },
    async cancelAppointment(id) {
      this.$confirm('确定要取消这个预约吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消'
      }).then(async () => {
        try {
          await appointmentAPI.cancel(id)
          this.$message.success('取消成功')
          await this.loadAppointments()
        } catch (e) {
          this.$message.error('取消失败')
        }
      })
    },
    exportAppointments() {
      let content = '预约编号,患者姓名,医生,就诊日期,时段,状态\n'
      this.allAppointments.forEach(a => {
        content += `${a.id},${a.patientName},${a.doctorName},${a.date},${a.timeSlot},${this.getStatusText(a.status)}\n`
      })
      
      const blob = new Blob([content], { type: 'text/csv;charset=utf-8;' })
      const link = document.createElement('a')
      link.href = URL.createObjectURL(blob)
      link.download = `预约列表_${new Date().toLocaleDateString()}.csv`
      link.click()
      this.$message.success('导出成功')
    }
  }
}
</script>

<style scoped>
.appointments {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
</style>