<template>
  <div class="hr-job-page">
    <div class="page-header">
      <h2>岗位管理</h2>
      <button class="create-btn" @click="$router.push('/hr/jobs/create')">+ 发布新岗位</button>
    </div>

    <div class="search-bar">
      <input
        v-model="queryParams.keyword"
        type="text"
        placeholder="搜索岗位名称"
        class="search-input"
        @keyup.enter="handleSearch"
      />
      <select v-model="queryParams.tag" class="filter-select">
        <option :value="-1">全部标签</option>
        <option v-for="t in tagList" :key="t.id" :value="t.id">{{ t.tagName }}</option>
      </select>
      <button class="search-btn" @click="handleSearch">搜 索</button>
      <button class="reset-btn" @click="handleReset">重 置</button>
    </div>

    <div class="job-list" v-if="jobList.length > 0">
      <table class="job-table">
        <thead>
          <tr>
            <th>岗位名称</th>
            <th>标签</th>
            <th>薪资范围</th>
            <th>工作地点</th>
            <th>经验/学历</th>
            <th>招聘人数</th>
            <th>更新时间</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="job in jobList" :key="job.id" class="clickable-row" @click="goDetail(job)">
            <td class="title-cell">{{ job.title }}</td>
            <td><span class="tag-badge">{{ job.tag || '-' }}</span></td>
            <td class="salary-cell">{{ formatSalary(job.salaryMin, job.salaryMax) }}</td>
            <td>{{ job.location }}</td>
            <td>{{ job.experience }} / {{ job.education }}</td>
            <td>{{ job.headcount }}人</td>
            <td>{{ formatDate(job.updatedAt) }}</td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="empty-tip" v-else-if="!loading && searched">
      <p>暂无岗位数据</p>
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
import { getHrJobList, getJobTagList, type HrJobItem } from '../api/hrJob'

const router = useRouter()

const loading = ref(false)
const searched = ref(false)
const jobList = ref<HrJobItem[]>([])
const total = ref(0)
const pages = ref(0)
const pageNum = ref(1)
const pageSize = 10

const queryParams = reactive({
  keyword: '',
  tag: -1 as number
})

const tagList = ref<{ id: number; tagName: string }[]>([])

function formatSalary(min: number, max: number) {
  const k1 = Math.round(min / 1000)
  const k2 = Math.round(max / 1000)
  return `${k1}K-${k2}K`
}

function formatDate(str: string | undefined) {
  if (!str) return '-'
  return str.substring(0, 10)
}

async function fetchTags() {
  try {
    const res = await getJobTagList()
    if (res.code === 200) {
      tagList.value = res.data || []
    }
  } catch {}
}

async function fetchJobs() {
  loading.value = true
  try {
    const params: any = { pageNum: pageNum.value, pageSize }
    if (queryParams.keyword) params.keyword = queryParams.keyword
    if (queryParams.tag >= 0) params.tag = queryParams.tag
    const res = await getHrJobList(params)
    if (res.code === 200) {
      jobList.value = res.data.list || []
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
  fetchJobs()
}

function handleReset() {
  queryParams.keyword = ''
  queryParams.tag = -1
  pageNum.value = 1
  fetchJobs()
}

function changePage(page: number) {
  pageNum.value = page
  fetchJobs()
}

function goDetail(job: HrJobItem) {
  router.push(`/hr/jobs/${job.id}`)
}

onMounted(() => {
  fetchTags()
  fetchJobs()
})
</script>

<style scoped>
.hr-job-page {
  max-width: 1100px;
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

.create-btn {
  padding: 9px 24px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  cursor: pointer;
  transition: opacity 0.3s;
}
.create-btn:hover { opacity: 0.85; }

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
  min-width: 180px;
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

.job-list {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  overflow-x: auto;
}

.job-table {
  width: 100%;
  border-collapse: collapse;
}

.job-table th {
  padding: 12px 16px;
  text-align: left;
  font-size: 13px;
  font-weight: 600;
  color: #666;
  background: #fafafa;
  border-bottom: 1px solid #eee;
  white-space: nowrap;
}

.job-table td {
  padding: 12px 16px;
  font-size: 13px;
  color: #444;
  border-bottom: 1px solid #f5f5f5;
  white-space: nowrap;
}

.clickable-row {
  cursor: pointer;
  transition: background 0.2s;
}
.clickable-row:hover {
  background: #f0f4ff;
}

.title-cell {
  font-weight: 600;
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
