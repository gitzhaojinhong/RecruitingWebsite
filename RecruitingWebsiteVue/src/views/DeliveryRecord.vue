<template>
  <div class="delivery-page">
    <div class="page-header">
      <h2>投递记录</h2>
      <select v-model="filterStatus" class="status-filter" @change="fetchData">
        <option value="">全部状态</option>
        <option value="1">待处理</option>
        <option value="2">已查看</option>
      </select>
    </div>

    <div class="record-list" v-if="list.length > 0">
      <div v-for="item in list" :key="item.id" class="record-card">
        <div class="record-top">
          <h3 class="job-title">{{ item.job?.title }}</h3>
          <span :class="['status-badge', statusClass(item.status)]">{{ item.statusText }}</span>
        </div>
        <div class="record-middle">
          <span class="company-name">{{ item.company?.name }}</span>
          <span class="divider">|</span>
          <span class="salary">{{ formatSalary(item.job?.salaryMin, item.job?.salaryMax) }}</span>
          <span class="divider">|</span>
          <span>📍 {{ item.job?.location }}</span>
        </div>
        <div class="record-bottom">
          <span>投递时间：{{ formatDate(item.createdAt) }}</span>
          <span v-if="item.updatedAt !== item.createdAt">更新：{{ formatDate(item.updatedAt) }}</span>
        </div>
      </div>
    </div>

    <div class="empty-tip" v-else-if="!loading">
      <p>暂无投递记录</p>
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
import { getMyApplications, type ApplicationItem } from '../api/profile'

const loading = ref(false)
const list = ref<ApplicationItem[]>([])
const total = ref(0)
const pages = ref(0)
const pageNum = ref(1)
const pageSize = 10
const filterStatus = ref<string>('')

function formatSalary(min?: number, max?: number) {
  if (!min || !max) return '-'
  const k1 = Math.round(min / 1000)
  const k2 = Math.round(max / 1000)
  return `${k1}K-${k2}K`
}

function formatDate(str: string | undefined) {
  if (!str) return '-'
  return str.replace('T', ' ').substring(0, 16)
}

function statusClass(status: number): string {
  const map: Record<number, string> = {
    1: 'status-pending',
    2: 'status-viewed'
  }
  return map[status] || ''
}

async function fetchData() {
  loading.value = true
  try {
    const params: any = { pageNum: pageNum.value, pageSize }
    if (filterStatus.value) params.status = Number(filterStatus.value)
    const res = await getMyApplications(params)
    if (res.code === 200) {
      list.value = res.data.list || []
      total.value = res.data.total || 0
      pages.value = res.data.pages || 0
    }
  } finally {
    loading.value = false
  }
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
.delivery-page {
  max-width: 800px;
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

.record-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.record-card {
  background: #fff;
  border-radius: 8px;
  padding: 18px 22px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.record-top {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.job-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.status-badge {
  padding: 3px 12px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.status-pending { background: #fff7e6; color: #fa8c16; }
.status-viewed { background: #e6f7ff; color: #1890ff; }

.record-middle {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #888;
  margin-bottom: 8px;
  flex-wrap: wrap;
}

.company-name {
  font-weight: 500;
  color: #555;
}

.salary {
  color: #ff6b35;
  font-weight: 600;
}

.divider {
  color: #ddd;
}

.record-bottom {
  font-size: 12px;
  color: #bbb;
  display: flex;
  gap: 16px;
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
