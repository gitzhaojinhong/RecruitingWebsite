<template>
  <div class="hr-interview-page">
    <div class="page-header">
      <h2>面试管理</h2>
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
        <option value="0">待参加</option>
        <option value="1">确认参加</option>
        <option value="2">放弃参加</option>
        <option value="3">面试通过</option>
        <option value="4">面试淘汰</option>
      </select>
      <button class="search-btn" @click="handleSearch">搜 索</button>
      <button class="reset-btn" @click="handleReset">重 置</button>
    </div>

    <div class="interview-list" v-if="interviewList.length > 0">
      <table class="interview-table">
        <thead>
          <tr>
            <th>岗位名称</th>
            <th>求职者</th>
            <th>联系方式</th>
            <th>面试时间</th>
            <th>面试地点</th>
            <th>状态</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in interviewList" :key="item.id" class="clickable-row" @click="viewDetail(item)">
            <td class="title-cell">{{ item.job?.title }}</td>
            <td>{{ item.seekerName }}</td>
            <td>{{ item.seekerPhone }}</td>
            <td>{{ formatDateTime(item.interviewTime) }}</td>
            <td>{{ item.interviewLocation }}</td>
            <td><span :class="['status-badge', statusClass(item.status)]">{{ item.statusText || statusText(item.status) }}</span></td>
          </tr>
        </tbody>
      </table>
    </div>

    <div class="empty-tip" v-else-if="!loading && searched">
      <p>暂无面试记录</p>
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
import { getHrInterviewList, type HrInterviewItem } from '../api/hrInterview'
import { getJobTagList } from '../api/hrJob'

const router = useRouter()

const loading = ref(false)
const searched = ref(false)
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)
const pages = ref(0)

const queryParams = ref({
  keyword: '',
  tag: -1 as number,
  status: -1 as number
})

const interviewList = ref<HrInterviewItem[]>([])
const tagList = ref<{ id: number; tagName: string }[]>([])

onMounted(() => {
  fetchTags()
  fetchData()
})

async function fetchTags() {
  try {
    const res = await getJobTagList()
    if (res.code === 200) {
      tagList.value = res.data || []
    }
  } catch (e) {
    console.error('获取标签失败', e)
  }
}

async function fetchData() {
  loading.value = true
  try {
    const params: Record<string, any> = {
      pageNum: pageNum.value,
      pageSize: pageSize.value
    }
    if (queryParams.value.keyword) params.keyword = queryParams.value.keyword
    if (queryParams.value.tag > 0) params.tag = queryParams.value.tag
    if (queryParams.value.status >= 0) params.status = queryParams.value.status

    const res = await getHrInterviewList(params)
    if (res.code === 200) {
      interviewList.value = res.data.list || []
      total.value = res.data.total || 0
      pages.value = res.data.pages || 0
      searched.value = true
    }
  } catch (e) {
    console.error('获取面试列表失败', e)
  } finally {
    loading.value = false
  }
}

function handleSearch() {
  pageNum.value = 1
  fetchData()
}

function handleReset() {
  queryParams.value = { keyword: '', tag: -1, status: -1 }
  pageNum.value = 1
  fetchData()
}

function changePage(p: number) {
  pageNum.value = p
  fetchData()
}

function viewDetail(item: HrInterviewItem) {
  router.push(`/hr/interviews/${item.id}`)
}

function formatDateTime(dateStr: string): string {
  if (!dateStr) return '-'
  const d = new Date(dateStr)
  const y = d.getFullYear()
  const m = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const h = String(d.getHours()).padStart(2, '0')
  const min = String(d.getMinutes()).padStart(2, '0')
  return `${y}-${m}-${day} ${h}:${min}`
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
</script>

<style scoped>
.hr-interview-page {
  max-width: 1200px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.page-header h2 {
  font-size: 22px;
  color: #333;
  font-weight: 600;
}

.search-bar {
  display: flex;
  gap: 12px;
  align-items: center;
  background: #fff;
  padding: 16px 20px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
  margin-bottom: 20px;
  flex-wrap: wrap;
}

.search-input {
  flex: 1;
  min-width: 200px;
  padding: 8px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.3s;
}

.search-input:focus {
  border-color: #667eea;
}

.filter-select {
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  cursor: pointer;
  min-width: 120px;
}

.search-btn,
.reset-btn {
  padding: 8px 20px;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.search-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
}

.search-btn:hover {
  opacity: 0.9;
}

.reset-btn {
  background: #f5f5f5;
  color: #666;
}

.reset-btn:hover {
  background: #eee;
}

.interview-list {
  background: #fff;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.interview-table {
  width: 100%;
  border-collapse: collapse;
}

.interview-table th {
  background: #fafafa;
  padding: 12px 16px;
  text-align: left;
  font-size: 13px;
  color: #888;
  font-weight: 500;
  border-bottom: 1px solid #eee;
}

.interview-table td {
  padding: 14px 16px;
  border-bottom: 1px solid #f5f5f5;
  font-size: 14px;
  color: #555;
}

.interview-table tr:hover {
  background: #fafbfc;
}

.clickable-row {
  cursor: pointer;
  transition: background 0.2s;
}
.clickable-row:hover {
  background: #f0f4ff;
}

.title-cell {
  font-weight: 500;
  color: #333;
}

.action-cell {
  display: flex;
  gap: 8px;
}

.link-btn {
  padding: 5px 12px;
  border: none;
  border-radius: 4px;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.2s;
}

.link-btn.view {
  background: #e8f0fe;
  color: #1967d2;
}

.link-btn.view:hover {
  background: #d2e3fc;
}

.status-badge {
  display: inline-block;
  padding: 3px 10px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.status-wait {
  background: #fff7e6;
  color: #fa8c16;
}

.status-confirm {
  background: #e6f7ff;
  color: #1890ff;
}

.status-abandon {
  background: #f5f5f5;
  color: #999;
}

.status-pass {
  background: #f6ffed;
  color: #52c41a;
}

.status-fail {
  background: #fff2f0;
  color: #ff4d4f;
}

.empty-tip {
  text-align: center;
  padding: 60px 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.empty-tip p {
  color: #999;
  font-size: 15px;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 16px;
  margin-top: 20px;
  padding: 16px 0;
}

.pagination button {
  padding: 8px 18px;
  border: 1px solid #ddd;
  border-radius: 6px;
  background: #fff;
  color: #555;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.pagination button:hover:not(:disabled) {
  border-color: #667eea;
  color: #667eea;
}

.pagination button:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  font-size: 14px;
  color: #666;
}
</style>
