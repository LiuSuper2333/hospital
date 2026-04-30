<template>
  <div class="records">
    <el-card>
      <h3>历史就诊记录</h3>
      
      <el-table :data="records" border>
        <el-table-column prop="id" label="病历编号" />
        <el-table-column prop="patientName" label="患者姓名" />
        <el-table-column prop="recordTime" label="记录时间" />
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="primary" size="small" @click="viewRecord(scope.row)">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
    
    <el-dialog title="病历详情" :visible.sync="showDetailDialog" width="600px">
      <div v-if="selectedRecord" class="record-detail">
        <div class="detail-item">
          <span class="label">患者：</span>
          <span class="value">{{ selectedRecord.patientName }}</span>
        </div>
        <div class="detail-item">
          <span class="label">记录时间：</span>
          <span class="value">{{ selectedRecord.recordTime }}</span>
        </div>
        <div class="detail-section">
          <span class="section-title">症状描述</span>
          <p>{{ selectedRecord.symptoms }}</p>
        </div>
        <div class="detail-section">
          <span class="section-title">诊断结果</span>
          <p>{{ selectedRecord.diagnosis }}</p>
        </div>
        <div class="detail-section">
          <span class="section-title">医嘱</span>
          <p>{{ selectedRecord.advice }}</p>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="showDetailDialog = false">关闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { medicalRecordAPI, userAPI } from '../../api'

export default {
  name: 'DoctorRecords',
  data() {
    return {
      records: [],
      showDetailDialog: false,
      selectedRecord: null,
      userMap: {}
    }
  },
  async created() {
    await this.loadRecords()
  },
  methods: {
    async loadRecords() {
      const user = JSON.parse(localStorage.getItem('user'))
      try {
        const data = await medicalRecordAPI.getByDoctor(user.id)
        this.records = data
        await this.loadUserNames()
      } catch (e) {
        this.$message.error('加载病历失败')
      }
    },
    async loadUserNames() {
      const userIds = [...new Set(this.records.map(r => r.userId))]
      for (const id of userIds) {
        try {
          const user = await userAPI.getById(id)
          this.userMap[id] = user
        } catch (e) {}
      }
      
      this.records = this.records.map(r => ({
        ...r,
        patientName: this.userMap[r.userId]?.name || '未知'
      }))
    },
    viewRecord(record) {
      this.selectedRecord = record
      this.showDetailDialog = true
    }
  }
}
</script>

<style scoped>
.records {
  padding: 20px;
}

.record-detail {
  padding: 10px;
}

.detail-item {
  margin-bottom: 15px;
}

.label {
  color: #999;
  width: 80px;
  display: inline-block;
}

.value {
  color: #333;
}

.detail-section {
  margin-bottom: 20px;
}

.section-title {
  font-weight: bold;
  color: #333;
  margin-bottom: 10px;
  display: block;
}

.detail-section p {
  background: #f8f9fa;
  padding: 10px;
  border-radius: 5px;
  margin: 0;
}
</style>