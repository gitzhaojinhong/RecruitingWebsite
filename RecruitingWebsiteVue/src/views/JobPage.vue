<template>
  <div class="job-page">
    <div class="search-section">
      <div class="search-bar">
        <div class="search-input-wrapper">
          <svg class="search-icon" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <circle cx="11" cy="11" r="8"></circle>
            <path d="m21 21-4.35-4.35"></path>
          </svg>
          <input
            v-model="queryParams.keyword"
            type="text"
            placeholder="搜索职位名称、关键词"
            class="search-input"
            @keyup.enter="handleSearch"
          />
        </div>

        <input
          v-model="queryParams.location"
          type="text"
          placeholder="工作地点"
          class="location-input"
        />

        <select v-model="queryParams.experience" class="filter-select">
          <option value="">经验要求</option>
          <option value="无经验">无经验</option>
          <option value="1~3年">1~3年</option>
          <option value="3~5年">3~5年</option>
          <option value="5年以上">5年以上</option>
        </select>

        <select v-model="queryParams.education" class="filter-select">
          <option value="">学历要求</option>
          <option value="专科">专科</option>
          <option value="本科">本科</option>
          <option value="研究生硕士">硕士研究生</option>
          <option value="研究生博士">博士研究生</option>
        </select>

        <button class="search-btn" @click="handleSearch">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5">
            <circle cx="11" cy="11" r="8"></circle>
            <path d="m21 21-4.35-4.35"></path>
          </svg>
          搜索
        </button>

        <button class="reset-btn" @click="handleReset">重置</button>
      </div>
    </div>

    <div class="job-list" v-if="jobList.length > 0">
      <div
        v-for="job in jobList"
        :key="job.id"
        class="job-card"
        @click="goDetail(job)"
      >
        <div class="card-header">
          <h3 class="job-title">{{ job.title }}</h3>
          <span class="salary">{{ formatSalary(job.salaryMin, job.salaryMax) }}</span>
        </div>

        <div class="card-info">
          <span class="company-name">{{ job.company?.name }}</span>
          <span class="separator">·</span>
          <span>{{ job.experience }}</span>
          <span class="separator">·</span>
          <span>{{ job.education }}</span>
        </div>

        <div class="card-footer">
          <div class="location-tag">
            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
              <path d="M20 10c0 6-8 12-8 12s-8-6-8-12a8 8 0 0 1 16 0Z"></path>
              <circle cx="12" cy="10" r="3"></circle>
            </svg>
            {{ job.location }}
          </div>
          
          <div class="tags" v-if="job.tags && job.tags.length > 0">
            <span v-for="(tag, idx) in job.tags.slice(0, 3)" :key="idx" class="tag">{{ tag }}</span>
          </div>
        </div>
      </div>
    </div>

    <div class="empty-state" v-else-if="!loading && searched">
      <div class="empty-icon">📭</div>
      <p>暂无符合条件的职位</p>
      <p class="empty-hint">试试调整搜索条件或重置筛选器</p>
    </div>

    <div class="pagination" v-if="total > queryParams.pageSize">
      <button 
        class="page-btn" 
        :disabled="queryParams.pageNum <= 1" 
        @click="changePage(queryParams.pageNum - 1)"
      >
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <polyline points="15 18 9 12 15 6"></polyline>
        </svg>
        上一页
      </button>
      
      <span class="page-info">{{ queryParams.pageNum }} / {{ pages }}</span>
      
      <button 
        class="page-btn" 
        :disabled="queryParams.pageNum >= pages" 
        @click="changePage(queryParams.pageNum + 1)"
      >
        下一页
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
          <polyline points="9 18 15 12 9 6"></polyline>
        </svg>
      </button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { searchJobs, type JobSearchParams, type JobItem } from '../api/job'
import { saveJobData } from '../stores/jobState'

const router = useRouter()

const loading = ref(false)
const searched = ref(false)
const jobList = ref<JobItem[]>([])
const total = ref(0)
const pages = ref(0)

const queryParams = reactive<JobSearchParams>({
  pageNum: 1,
  pageSize: 10,
  keyword: '',
  location: '',
  experience: '',
  education: ''
})

function formatSalary(min: number, max: number) {
  const k1 = Math.round(min / 1000)
  const k2 = Math.round(max / 1000)
  return `${k1}K-${k2}K`
}

async function fetchJobs() {
  loading.value = true
  try {
    const res = await searchJobs({ ...queryParams })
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
  queryParams.pageNum = 1
  fetchJobs()
}

function handleReset() {
  queryParams.keyword = ''
  queryParams.location = ''
  queryParams.experience = ''
  queryParams.education = ''
  queryParams.salaryMin = undefined
  queryParams.salaryMax = undefined
  queryParams.pageNum = 1
  fetchJobs()
}

function changePage(page: number) {
  queryParams.pageNum = page
  fetchJobs()
}

function goDetail(job: JobItem) {
  console.log('=== goDetail START ===')
  console.log('goDetail job object:', job)
  console.log('goDetail job.id:', job.id, 'type:', typeof job.id)
  console.log('goDetail job.title:', job.title)
  console.log('goDetail job.salaryMin:', job.salaryMin, 'salaryMax:', job.salaryMax)
  console.log('goDetail job.company:', job.company?.name)

  saveJobData(job)

  console.log('=== before router.push ===')
  router.push(`/home/jobs/${job.id}`)
  console.log('=== after router.push ===')
}

onMounted(() => {
  fetchJobs()
})
</script>

<style scoped>
.job-page {
  max-width: 1000px;
  margin: 0 auto;
}

.search-section {
  margin-bottom: 28px;
}

.search-bar {
  display: flex;
  gap: 12px;
  align-items: center;
  background: white;
  padding: 20px 24px;
  border-radius: 14px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  flex-wrap: wrap;

  @media (max-width: 768px) {
    padding: 16px;
    gap: 10px;
  }
}

.search-input-wrapper {
  flex: 1;
  min-width: 240px;
  position: relative;
  
  @media (max-width: 768px) {
    min-width: 100%;
    flex-basis: 100%;
  }
}

.search-icon {
  position: absolute;
  left: 14px;
  top: 50%;
  transform: translateY(-50%);
  color: var(--text-muted);
  pointer-events: none;
}

.search-input {
  width: 100%;
  padding: 11px 14px 11px 42px;
  border: 1.5px solid var(--border-color);
  border-radius: 10px;
  font-size: 14px;
  transition: all 0.2s ease;
  background: white;

  &::placeholder {
    color: var(--text-muted);
  }

  &:focus {
    border-color: var(--primary);
    box-shadow: 0 0 0 3px rgba(3, 105, 161, 0.08);
  }
}

.location-input {
  min-width: 140px;
  max-width: 180px;
  padding: 11px 14px;
  border: 1.5px solid var(--border-color);
  border-radius: 10px;
  font-size: 14px;
  transition: all 0.2s ease;
  background: white;

  &:focus {
    border-color: var(--primary);
    box-shadow: 0 0 0 3px rgba(3, 105, 161, 0.08);
  }

  @media (max-width: 768px) {
    min-width: 120px;
    max-width: none;
    flex: 1;
  }
}

.filter-select {
  padding: 11px 14px;
  border: 1.5px solid var(--border-color);
  border-radius: 10px;
  font-size: 14px;
  color: var(--text-secondary);
  cursor: pointer;
  background: white;
  transition: all 0.2s ease;
  min-width: 130px;

  &:focus {
    border-color: var(--primary);
    box-shadow: 0 0 0 3px rgba(3, 105, 161, 0.08);
  }

  @media (max-width: 768px) {
    min-width: 110px;
    flex: 1;
  }
}

.search-btn,
.reset-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 11px 22px;
  border: none;
  border-radius: 10px;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s ease;
  white-space: nowrap;
}

.search-btn {
  background: var(--primary);
  color: white;

  &:hover {
    background: var(--primary-light);
    transform: translateY(-1px);
    box-shadow: var(--shadow-md);
  }
}

.reset-btn {
  background: var(--bg-light);
  color: var(--text-secondary);

  &:hover {
    background: var(--border-light);
    color: var(--text-primary);
  }
}

.job-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.job-card {
  background: white;
  border-radius: 14px;
  padding: 24px 28px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  cursor: pointer;
  transition: all 0.25s ease;

  &:hover {
    box-shadow: var(--shadow-hover);
    transform: translateY(-3px);
    border-color: var(--primary-light);
  }
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 14px;
}

.job-title {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  flex: 1;
  margin-right: 20px;
}

.salary {
  font-size: 19px;
  font-weight: 700;
  color: #FF6B35;
  white-space: nowrap;
}

.card-info {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  color: var(--text-secondary);
  margin-bottom: 14px;
  flex-wrap: wrap;
}

.company-name {
  color: var(--text-primary);
  font-weight: 500;
}

.separator {
  color: var(--text-muted);
}

.card-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  flex-wrap: wrap;
  gap: 12px;
}

.location-tag {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: var(--text-muted);
  
  svg {
    opacity: 0.7;
  }
}

.tags {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.tag {
  padding: 4px 12px;
  background: var(--primary-bg);
  color: var(--primary);
  border-radius: 6px;
  font-size: 12px;
  font-weight: 500;
}

.empty-state {
  text-align: center;
  padding: 80px 20px;
}

.empty-icon {
  font-size: 56px;
  margin-bottom: 16px;
}

.empty-state p {
  font-size: 16px;
  color: var(--text-secondary);
  margin-bottom: 6px;
}

.empty-hint {
  font-size: 14px !important;
  color: var(--text-muted) !important;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 20px;
  margin-top: 32px;
}

.page-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 10px 20px;
  border: 1.5px solid var(--border-color);
  border-radius: 10px;
  background: white;
  font-size: 14px;
  font-weight: 500;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all 0.2s ease;

  &:hover:not(:disabled) {
    border-color: var(--primary);
    color: var(--primary);
    background: var(--primary-bg);
  }

  &:disabled {
    opacity: 0.4;
    cursor: not-allowed;
    
    &:hover {
      border-color: var(--border-color);
      color: var(--text-secondary);
      background: white;
    }
  }
}

.page-info {
  font-size: 14px;
  font-weight: 500;
  color: var(--text-secondary);
  min-width: 60px;
  text-align: center;
}
</style>
