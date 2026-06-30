<template>
  <div class="interview-page">
    <div class="page-header">
      <h2>面试通知</h2>
      <select v-model="filterStatus" class="status-filter" @change="fetchData">
        <option :value="-1">全部状态</option>
        <option :value="0">待参加</option>
        <option :value="1">确认参加</option>
        <option :value="2">放弃参加</option>
        <option :value="3">面试通过</option>
        <option :value="4">面试淘汰</option>
      </select>
    </div>

    <div class="interview-list" v-if="list.length > 0">
      <div v-for="item in list" :key="item.id" class="interview-card clickable-card" @click="goToDetail(item)">
        <div class="card-top">
          <h3>{{ item.job?.title }}</h3>
          <span :class="['status-badge', statusClass(item.status)]">{{ item.statusText || statusText(item.status) }}</span>
        </div>
        <div class="company-row">
          <span class="company-name">{{ item.company?.name }}</span>
        </div>
        <div class="detail-grid">
          <div class="detail-item">
            <span class="label">⏰ 面试时间</span>
            <span class="value">{{ formatDate(item.interviewTime) }}</span>
          </div>
          <div class="detail-item">
            <span class="label">📍 面试地点</span>
            <span class="value">{{ item.interviewLocation || '-' }}</span>
          </div>
          <div class="detail-item">
            <span class="label">👤 联系人</span>
            <span class="value">{{ item.contactPerson || '-' }}</span>
          </div>
          <div class="detail-item">
            <span class="label">📞 联系电话</span>
            <span class="value">{{ item.contactPhone || '-' }}</span>
          </div>
        </div>
      </div>
    </div>

    <div class="empty-tip" v-else-if="!loading">
      <p>暂无面试通知</p>
    </div>

    <div class="pagination" v-if="pages > 1">
      <button :disabled="pageNum <= 1" @click="changePage(pageNum - 1)">上一页</button>
      <span class="page-info">{{ pageNum }} / {{ pages }}</span>
      <button :disabled="pageNum >= pages" @click="changePage(pageNum + 1)">下一页</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getMyInterviews, type InterviewItem } from '../api/profile'

const router = useRouter()
const loading = ref(false)
const list = ref<InterviewItem[]>([])
const total = ref(0)
const pages = ref(0)
const pageNum = ref(1)
const pageSize = 10
const filterStatus = ref<number>(-1)

function formatDate(str: string | undefined) {
  if (!str) return '-'
  return str.replace('T', ' ').substring(0, 16)
}

function statusClass(status: number | null): string {
  const map: Record<number, string> = {
    0: 'status-wait',
    1: 'status-confirm',
    2: 'status-abandon',
    3: 'status-pass',
    4: 'status-fail'
  }
  return map[status ?? -1] || ''
}

function statusText(status: number | null): string {
  const map: Record<number, string> = {
    0: '待参加',
    1: '确认参加',
    2: '放弃参加',
    3: '面试通过',
    4: '面试淘汰'
  }
  return map[status ?? -1] || String(status)
}

async function fetchData() {
  loading.value = true
  try {
    const params: any = { pageNum: pageNum.value, pageSize }
    if (filterStatus.value >= 0) params.status = filterStatus.value
    const res = await getMyInterviews(params)
    if (res.code === 200) {
      list.value = res.data.list || []
      total.value = res.data.total || 0
      pages.value = res.data.pages || 0
    }
  } finally {
    loading.value = false
  }
}

function goToDetail(item: InterviewItem) {
  router.push({ name: 'InterviewDetail', params: { id: String(item.id) }, query: { data: JSON.stringify(item) } })
}

function changePage(page: number) {
  pageNum.value = page
  fetchData()
}

onMounted(() => {
  fetchData()
})
</script>

<style scoped>
.interview-page {
  max-width: 850px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  font-size: 20px;
  color: #333;
}

.status-filter {
  padding: 7px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 13px;
  outline: none;
  cursor: pointer;
  background: #fff;
}

.interview-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.interview-card {
  background: #fff;
  border-radius: 8px;
  padding: 20px 24px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.clickable-card {
  cursor: pointer;
  transition: background-color 0.2s;
}
.clickable-card:hover {
  background: #fafbff;
}

.card-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
}

.card-top h3 {
  font-size: 17px;
  font-weight: 600;
  color: #333;
}

.status-badge {
  padding: 3px 12px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}
.status-wait { background: #fff7e6; color: #fa8c16; }
.status-confirm { background: #f6ffed; color: #52c41a; }
.status-abandon { background: #f5f5f5; color: #999; }
.status-pass { background: #e6fffb; color: #13c2c2; }
.status-fail { background: #fff1f0; color: #ff4d4f; }

.company-row {
  margin-bottom: 14px;
}

.company-name {
  font-size: 14px;
  color: #667eea;
  font-weight: 500;
}

.detail-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
}

.detail-item {
  display: flex;
  flex-direction: column;
  gap: 3px;
}

.detail-item .label {
  font-size: 12px;
  color: #999;
}

.detail-item .value {
  font-size: 14px;
  color: #444;
}

.empty-tip {
  text-align: center;
  padding: 60px 0;
  color: #aaa;
  font-size: 15px;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 16px;
  margin-top: 24px;
}

.pagination button {
  padding: 8px 18px;
  border: 1px solid #ddd;
  border-radius: 6px;
  background: #fff;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.pagination button:hover:not(:disabled) {
  border-color: #667eea;
  color: #667eea;
}

.pagination button:disabled {
  opacity: 0.4;
  cursor: not-allowed;
}

.page-info {
  font-size: 14px;
  color: #666;
}
</style>
