<template>
  <div class="company-detail">
    <!-- 公司信息头部 -->
    <div class="detail-header">
      <button class="back-btn" @click="$router.push('/home/companies')">← 返回列表</button>
      <div class="header-body" v-if="companyInfo">
        <div class="header-top">
          <img
            v-if="companyInfo.logo"
            :src="companyInfo.logo"
            class="logo-large"
            alt="logo"
            @error="(e: Event) => (e.target as HTMLImageElement).src = ''"
          />
          <div v-else class="logo-placeholder-large">
            {{ companyInfo.name?.charAt(0) }}
          </div>
          <div class="header-text">
            <h1>{{ companyInfo.name }}</h1>
            <div class="header-tags">
              <span class="tag">{{ companyInfo.companyTag }}</span>
              <span class="tag">{{ companyInfo.size }}</span>
              <span class="tag">📍 {{ companyInfo.address }}</span>
            </div>
          </div>
        </div>
        <div class="description" v-if="companyInfo.description">
          <p>{{ companyInfo.description }}</p>
        </div>
      </div>
    </div>

    <!-- 公司职位列表 -->
    <div class="jobs-section">
      <div class="section-header">
        <h2>该公司在招职位</h2>
        <span class="job-count" v-if="jobTotal > 0">共 {{ jobTotal }} 个职位</span>
      </div>

      <div class="job-list" v-if="jobList.length > 0">
        <div
          v-for="job in jobList"
          :key="job.id"
          class="job-card"
          @click="goJobDetail(job)"
        >
          <div class="card-top">
            <h3 class="job-title">{{ job.title }}</h3>
            <span class="salary">{{ formatSalary(job.salaryMin, job.salaryMax) }}</span>
          </div>
          <div class="card-middle">
            <span>{{ job.experience }}</span>
            <span class="divider">|</span>
            <span>{{ job.education }}</span>
            <span class="divider">|</span>
            <span>📍 {{ job.location }}</span>
            <span class="divider">|</span>
            <span>招{{ job.headcount }}人</span>
          </div>
          <div class="card-bottom">
            <span class="tags">
              <span v-for="(tag, idx) in (job.tags || []).slice(0, 3)" :key="idx" class="tag">{{ tag }}</span>
            </span>
          </div>
        </div>
      </div>

      <div class="empty-jobs" v-else-if="!jobLoading">
        <p>该公司暂无在招职位</p>
      </div>

      <div class="pagination" v-if="jobPages > 1">
        <button :disabled="jobPage <= 1" @click="fetchJobs(jobPage - 1)">上一页</button>
        <span class="page-info">{{ jobPage }} / {{ jobPages }}</span>
        <button :disabled="jobPage >= jobPages" @click="fetchJobs(jobPage + 1)">下一页</button>
      </div>
    </div>

    <!-- 无数据提示 -->
    <div class="no-data" v-if="!companyInfo && !loading">
      <p>未找到公司信息，请返回列表重新选择</p>
      <button class="back-link" @click="$router.push('/home/companies')">← 返回公司列表</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { getCompanyDetail } from '../api/company'
import { searchJobs, type JobItem } from '../api/job'
import { loadJobData, saveJobData } from '../stores/jobState'

const route = useRoute()

const companyInfo = ref<any>(null)
const loading = ref(true)

const jobList = ref<JobItem[]>([])
const jobTotal = ref(0)
const jobPages = ref(0)
const jobPage = ref(1)
const jobPageSize = 10
const jobLoading = ref(false)

function formatSalary(min: number, max: number) {
  const k1 = Math.round(min / 1000)
  const k2 = Math.round(max / 1000)
  return `${k1}K-${k2}K`
}

async function loadCompanyDetail() {
  const companyId = Number(route.params.id)
  try {
    const res = await getCompanyDetail(companyId)
    if (res.code === 200) {
      companyInfo.value = res.data
    }
  } finally {
    loading.value = false
  }
}

async function fetchJobs(page: number = 1) {
  jobLoading.value = true
  jobPage.value = page
  try {
    const res = await searchJobs({
      companyId: Number(route.params.id),
      pageNum: page,
      pageSize: jobPageSize
    })
    if (res.code === 200) {
      jobList.value = res.data.list || []
      jobTotal.value = res.data.total || 0
      jobPages.value = res.data.pages || 0
    }
  } finally {
    jobLoading.value = false
  }
}

function goJobDetail(job: JobItem) {
  saveJobData(job)
  window.location.href = `/home/jobs/${job.id}`
}

onMounted(async () => {
  await loadCompanyDetail()
  fetchJobs()
})
</script>

<style scoped>
.company-detail {
  max-width: 900px;
  margin: 0 auto;
}

.detail-header {
  background: #fff;
  border-radius: 8px;
  padding: 28px 30px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  margin-bottom: 20px;
}

.back-btn {
  padding: 6px 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
  background: #fff;
  font-size: 13px;
  cursor: pointer;
  margin-bottom: 16px;
  color: #555;
  transition: all 0.3s;
}

.back-btn:hover {
  border-color: #667eea;
  color: #667eea;
}

.header-top {
  display: flex;
  align-items: center;
  gap: 20px;
}

.logo-large {
  width: 80px;
  height: 80px;
  border-radius: 12px;
  object-fit: contain;
  border: 1px solid #eee;
  flex-shrink: 0;
}

.logo-placeholder-large {
  width: 80px;
  height: 80px;
  border-radius: 12px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  font-size: 32px;
  font-weight: 700;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
}

.header-text h1 {
  font-size: 24px;
  color: #333;
  margin-bottom: 10px;
}

.header-tags {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
}

.header-tags .tag {
  padding: 4px 12px;
  background: #f0efff;
  color: #667eea;
  border-radius: 4px;
  font-size: 13px;
}

.description {
  margin-top: 16px;
  padding-top: 16px;
  border-top: 1px solid #f0f0f0;
}

.description p {
  font-size: 15px;
  line-height: 1.8;
  color: #666;
}

.jobs-section {
  background: #fff;
  border-radius: 8px;
  padding: 24px 28px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid #f0f0f0;
}

.section-header h2 {
  font-size: 18px;
  color: #333;
}

.job-count {
  font-size: 13px;
  color: #999;
}

.job-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.job-card {
  padding: 18px 22px;
  border: 1px solid #f0f0f0;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.2s;
}

.job-card:hover {
  border-color: #667eea;
  box-shadow: 0 2px 8px rgba(102, 126, 234, 0.15);
}

.card-top {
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

.salary {
  font-size: 16px;
  font-weight: 700;
  color: #ff6b35;
}

.card-middle {
  display: flex;
  align-items: center;
  gap: 6px;
  font-size: 13px;
  color: #888;
  margin-bottom: 8px;
  flex-wrap: wrap;
}

.divider {
  color: #ddd;
}

.card-bottom .tags {
  display: flex;
  gap: 6px;
  flex-wrap: wrap;
}

.card-bottom .tag {
  padding: 2px 10px;
  background: #f0efff;
  color: #667eea;
  border-radius: 4px;
  font-size: 12px;
}

.empty-jobs {
  text-align: center;
  padding: 40px 0;
  color: #bbb;
  font-size: 14px;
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

.no-data {
  text-align: center;
  padding: 80px 20px;
  color: #aaa;
  font-size: 15px;
}

.no-data p {
  margin-bottom: 16px;
}

.back-link {
  padding: 8px 22px;
  border: 1px solid #667eea;
  border-radius: 6px;
  background: transparent;
  color: #667eea;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.back-link:hover {
  background: #667eea;
  color: #fff;
}
</style>
