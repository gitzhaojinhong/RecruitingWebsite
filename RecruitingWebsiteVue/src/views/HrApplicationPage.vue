<template>
  <div class="hr-application-page">
    <div class="page-header">
      <h2>简历收件箱</h2>
    </div>

    <div class="search-bar">
      <input
        v-model="queryParams.keyword"
        type="text"
        placeholder="搜索岗位名称或求职者姓名"
        class="search-input"
        @keyup.enter="handleSearch"
      />
      <select v-model="queryParams.tag" class="filter-select">
        <option :value="-1">全部标签</option>
        <option v-for="t in tagList" :key="t.id" :value="t.id">{{ t.tagName }}</option>
      </select>
      <select v-model="queryParams.status" class="filter-select">
        <option :value="-1">全部状态</option>
        <option :value="1">待处理</option>
        <option :value="2">已查看</option>
      </select>
      <button class="search-btn" @click="handleSearch">搜 索</button>
      <button class="reset-btn" @click="handleReset">重 置</button>
    </div>

    <div class="application-list" v-if="applicationList.length > 0">
      <table class="application-table">
        <thead>
          <tr>
            <th>求职者</th>
            <th>应聘岗位</th>
            <th>标签</th>
            <th>薪资范围</th>
            <th>工作地点</th>
            <th>状态</th>
            <th>投递时间</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="app in applicationList" :key="app.id" class="clickable-row" @click="goToDetail(app.id)">
            <td class="name-cell">{{ app.seekerName }}</td>
            <td class="title-cell">{{ app.job?.title || '-' }}</td>
            <td><span class="tag-badge">{{ app.tag || '-' }}</span></td>
            <td class="salary-cell">{{ formatSalary(app.job?.salaryMin, app.job?.salaryMax) }}</td>
            <td>{{ app.job?.location || '-' }}</td>
            <td>
              <span :class="['status-badge', statusClass(app.status)]">{{ app.statusText }}</span>
            </td>
            <td>{{ formatDate(app.createdAt) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="empty-tip" v-else-if="!loading && searched">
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
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getHrApplicationList, type HrApplicationItem } from '../api/hrApplication'
import { getJobTagList, type JobTag } from '../api/hrJob'

const router = useRouter()
const loading = ref(false)
const searched = ref(false)
const applicationList = ref<HrApplicationItem[]>([])
const total = ref(0)
const pages = ref(0)
const pageNum = ref(1)
const pageSize = 10

const queryParams = reactive({
  keyword: '',
  tag: -1 as number,
  status: -1 as number | null
})

const tagList = ref<JobTag[]>([])

function formatSalary(min: number | undefined, max: number | undefined) {
  if (!min && !max) return '-'
  const k1 = Math.round((min || 0) / 1000)
  const k2 = Math.round((max || 0) / 1000)
  return `${k1}K-${k2}K`
}

function formatDate(str: string | undefined) {
  if (!str) return '-'
  return str.substring(0, 10)
}

function statusClass(status: number) {
  switch (status) {
    case 1: return 'pending'
    case 2: return 'reviewed'
    default: return ''
  }
}

async function fetchTags() {
  try {
    const res = await getJobTagList()
    if (res.code === 200) {
      tagList.value = res.data || []
    }
  } catch {}
}

async function fetchApplications() {
  loading.value = true
  try {
    const params: any = { pageNum: pageNum.value, pageSize }
    if (queryParams.keyword) params.keyword = queryParams.keyword
    if (queryParams.tag >= 0) params.tag = queryParams.tag
    if (queryParams.status >= 0) params.status = queryParams.status
    const res = await getHrApplicationList(params)
    if (res.code === 200) {
      applicationList.value = res.data.list || []
      total.value = res.data.total || 0
      pages.value = res.data.pages || 0
      searched.value = true
    }
  } finally {
    loading.value = false
  }
}

function handleSearch() {
  pageNum.value = 1
  fetchApplications()
}

function handleReset() {
  queryParams.keyword = ''
  queryParams.tag = -1
  queryParams.status = -1
  pageNum.value = 1
  fetchApplications()
}

function changePage(page: number) {
  pageNum.value = page
  fetchApplications()
}

function goToDetail(applicationId: number) {
  router.push({ name: 'HrApplicationDetail', params: { id: applicationId } })
}

onMounted(() => {
  fetchTags()
  fetchApplications()
})
</script>

<style scoped>
.hr-application-page {
  max-width: 1100px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  font-size: 22px;
  color: #333;
}

.search-bar {
  display: flex;
  gap: 10px;
  align-items: center;
  background: #fff;
  padding: 18px 20px;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  margin-bottom: 16px;
  flex-wrap: wrap;
}

.search-input {
  flex: 1;
  min-width: 200px;
  padding: 9px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.3s;
}
.search-input:focus { border-color: #667eea; }

.filter-select {
  padding: 9px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  cursor: pointer;
  background: #fff;
}

.search-btn, .reset-btn {
  padding: 9px 22px;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  cursor: pointer;
}
.search-btn { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: #fff; }
.reset-btn { background: #f0f0f0; color: #555; }

.application-list {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  overflow-x: auto;
}

.application-table {
  width: 100%;
  border-collapse: collapse;
}

.application-table th {
  padding: 12px 16px;
  text-align: left;
  font-size: 13px;
  font-weight: 600;
  color: #666;
  background: #fafafa;
  border-bottom: 1px solid #eee;
  white-space: nowrap;
}

.application-table td {
  padding: 12px 16px;
  font-size: 13px;
  color: #444;
  border-bottom: 1px solid #f5f5f5;
  white-space: nowrap;
}

.clickable-row {
  cursor: pointer;
  transition: background-color 0.2s;
}
.clickable-row:hover {
  background: #fafbff;
}

.name-cell {
  font-weight: 600;
  color: #333;
}

.title-cell {
  font-weight: 500;
  color: #333;
  max-width: 180px;
  overflow: hidden;
  text-overflow: ellipsis;
}

.salary-cell {
  color: #ff6b35;
  font-weight: 700;
}

.tag-badge {
  display: inline-block;
  padding: 2px 10px;
  background: #f0efff;
  color: #667eea;
  border-radius: 4px;
  font-size: 12px;
}

.status-badge {
  display: inline-block;
  padding: 2px 10px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}
.status-badge.pending {
  background: #fff7e6;
  color: #fa8c16;
}
.status-badge.reviewed {
  background: #e6f7ff;
  color: #1890ff;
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
  margin-top: 20px;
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
.pagination button:hover:not(:disabled) { border-color: #667eea; color: #667eea; }
.pagination button:disabled { opacity: 0.4; cursor: not-allowed; }
.page-info { font-size: 14px; color: #666; }
</style>
