<template>
  <div class="job-detail">
    <div v-if="jobInfo">
      <div class="detail-header">
        <button class="back-btn" @click="$router.push('/home/jobs')">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5">
            <polyline points="15 18 9 12 15 6"></polyline>
          </svg>
          返回列表
        </button>
        
        <div class="header-content">
          <h1>{{ jobInfo.title }}</h1>
          
          <div class="header-meta">
            <span class="salary-big">{{ formatSalary(jobInfo.salaryMin, jobInfo.salaryMax) }}</span>
            <div class="meta-items">
              <span class="meta-item">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M20 10c0 6-8 12-8 12s-8-6-8-12a8 8 0 0 1 16 0Z"></path>
                  <circle cx="12" cy="10" r="3"></circle>
                </svg>
                {{ jobInfo.location }}
              </span>
              <span class="meta-item">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <rect x="3" y="4" width="18" height="18" rx="2" ry="2"></rect>
                  <line x1="16" y1="2" x2="16" y2="6"></line>
                  <line x1="8" y1="2" x2="8" y2="6"></line>
                  <line x1="3" y1="10" x2="21" y2="10"></line>
                </svg>
                更新于 {{ jobInfo.updatedAt?.substring(0, 10) }}
              </span>
            </div>
          </div>
        </div>
      </div>

      <div class="detail-body">
        <section class="info-section">
          <h2>基本信息</h2>
          <div class="info-grid">
            <div class="info-row">
              <label>经验要求</label>
              <span>{{ jobInfo.experience }}</span>
            </div>
            <div class="info-row">
              <label>学历要求</label>
              <span>{{ jobInfo.education }}</span>
            </div>
            <div class="info-row">
              <label>招聘人数</label>
              <span>{{ jobInfo.headcount }}人</span>
            </div>
          </div>
        </section>

        <section class="info-section">
          <h2>公司信息</h2>
          <div class="company-info-card">
            <div class="company-logo-wrapper">
              <img 
                v-if="jobInfo.company?.logo" 
                :src="jobInfo.company.logo" 
                class="company-logo" 
                alt="公司 logo"
                @error="(e: Event) => (e.target as HTMLImageElement).style.display = 'none'"
              />
              <div v-if="!jobInfo.company?.logo" class="company-logo-placeholder">
                {{ jobInfo.company?.name?.charAt(0) }}
              </div>
            </div>
            <div class="company-detail">
              <p class="company-name">{{ jobInfo.company?.name }}</p>
              <p class="company-size">{{ jobInfo.company?.size }}</p>
            </div>
          </div>
        </section>

        <section class="info-section">
          <h2>职位描述</h2>
          <p class="description">{{ jobInfo.description }}</p>
        </section>

        <section class="info-section" v-if="jobInfo.tags && jobInfo.tags.length > 0">
          <h2>职位标签</h2>
          <div class="tag-list">
            <span v-for="(tag, idx) in jobInfo.tags" :key="idx" class="tag">{{ tag }}</span>
          </div>
        </section>

        <div class="action-bar">
          <button class="apply-btn" @click="openApplyModal">立即投递</button>
        </div>
      </div>
    </div>

    <div v-else class="no-data">
      <div class="no-data-icon">📋</div>
      <p>未找到职位信息，请返回列表重新选择</p>
      <button class="back-link" @click="$router.push('/home/jobs')">
        <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5">
          <polyline points="15 18 9 12 15 6"></polyline>
        </svg>
        返回职位列表
      </button>
    </div>

    <!-- 投递弹窗 -->
    <Teleport to="body">
      <div class="modal-overlay" v-if="showApplyModal" @click.self="closeApplyModal">
        <div class="modal-content">
          <div class="modal-header">
            <h3>选择简历投递</h3>
            <button class="close-btn" @click="closeApplyModal">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <line x1="18" y1="6" x2="6" y2="18"></line>
                <line x1="6" y1="6" x2="18" y2="18"></line>
              </svg>
            </button>
          </div>
          
          <div class="resume-list" v-if="resumes.length > 0">
            <label
              v-for="r in resumes"
              :key="r.id"
              class="resume-item"
              :class="{ selected: selectedResumeId === r.id }"
            >
              <input type="radio" name="resume" :value="r.id" v-model="selectedResumeId" />
              <div class="resume-info">
                <p class="resume-title">{{ r.title }}</p>
                <p class="resume-time">更新于 {{ r.updatedAt?.substring(0, 10) }}</p>
              </div>
            </label>
          </div>
          
          <div class="empty-resume" v-else-if="!resumeLoading">
            <div class="empty-resume-icon">📄</div>
            <p>暂无简历，请先创建简历</p>
          </div>
          
          <div class="modal-actions">
            <button class="cancel-btn" @click="closeApplyModal">取消</button>
            <button class="confirm-btn" :disabled="!selectedResumeId || applying" @click="confirmApply">
              {{ applying ? '投递中...' : '确认投递' }}
            </button>
          </div>
        </div>
      </div>
    </Teleport>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getMyResumes, applyJob, type ResumeItem } from '../api/job'
import { showMessage } from '../utils/message'
import type { JobItem } from '../api/job'
import { loadJobData } from '../stores/jobState'

const router = useRouter()

const jobInfo = ref<JobItem | null>(null)
const showApplyModal = ref(false)
const resumes = ref<ResumeItem[]>([])
const selectedResumeId = ref<number | null>(null)
const resumeLoading = ref(false)
const applying = ref(false)

function formatSalary(min: number, max: number) {
  const k1 = Math.round(min / 1000)
  const k2 = Math.round(max / 1000)
  return `${k1}K-${k2}K`
}

onMounted(() => {
  console.log('=== JobDetail onMounted START ===')
  const data = loadJobData()
  console.log('=== JobDetail data loaded ===', data)
  if (data) {
    jobInfo.value = data
    console.log('=== jobInfo assigned ===')
    console.log('jobInfo.value.title:', jobInfo.value?.title)
    console.log('jobInfo.value.salaryMin:', jobInfo.value?.salaryMin)
    console.log('jobInfo.value.company:', jobInfo.value?.company?.name)
  } else {
    console.warn('=== NO DATA FOUND ===')
  }
})

async function openApplyModal() {
  showApplyModal.value = true
  selectedResumeId.value = null
  resumeLoading.value = true
  try {
    const res = await getMyResumes()
    if (res.code === 200) {
      resumes.value = res.data || []
    }
  } finally {
    resumeLoading.value = false
  }
}

function closeApplyModal() {
  showApplyModal.value = false
  selectedResumeId.value = null
}

async function confirmApply() {
  if (!selectedResumeId.value || !jobInfo.value) return
  applying.value = true
  try {
    const res = await applyJob({
      jobId: jobInfo.value.id,
      resumeId: selectedResumeId.value
    })
    if (res.code === 200) {
      showMessage('投递成功', 'success')
      closeApplyModal()
    }
  } finally {
    applying.value = false
  }
}
</script>

<style scoped>
.job-detail {
  max-width: 900px;
  margin: 0 auto;
}

.detail-header {
  background: white;
  border-radius: 16px;
  padding: 32px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  margin-bottom: 24px;
}

.back-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 9px 18px;
  border: 1.5px solid var(--border-color);
  border-radius: 10px;
  background: white;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  color: var(--text-secondary);
  transition: all 0.2s ease;
  margin-bottom: 20px;

  &:hover {
    border-color: var(--primary);
    color: var(--primary);
    background: var(--primary-bg);
  }
}

.header-content h1 {
  font-size: 28px;
  color: var(--text-primary);
  margin-bottom: 20px;
  line-height: 1.3;

  @media (max-width: 768px) {
    font-size: 24px;
  }
}

.header-meta {
  display: flex;
  align-items: center;
  gap: 24px;
  flex-wrap: wrap;
}

.salary-big {
  font-size: 26px;
  font-weight: 700;
  color: #FF6B35;
}

.meta-items {
  display: flex;
  align-items: center;
  gap: 16px;
  flex-wrap: wrap;
}

.meta-item {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  font-size: 14px;
  color: var(--text-muted);

  svg {
    opacity: 0.7;
  }
}

.detail-body {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.info-section {
  background: white;
  border-radius: 16px;
  padding: 28px 32px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
}

.info-section h2 {
  font-size: 19px;
  color: var(--text-primary);
  margin-bottom: 20px;
  padding-bottom: 14px;
  border-bottom: 2px solid var(--border-light);
  font-weight: 600;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 20px;
  
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
    gap: 16px;
  }
}

.info-row label {
  display: block;
  font-size: 13px;
  color: var(--text-muted);
  margin-bottom: 6px;
  font-weight: 500;
  text-transform: uppercase;
  letter-spacing: 0.03em;
}

.info-row span {
  font-size: 15px;
  color: var(--text-primary);
  font-weight: 600;
}

.company-info-card {
  display: flex;
  align-items: center;
  gap: 18px;
}

.company-logo-wrapper {
  position: relative;
  flex-shrink: 0;
}

.company-logo {
  width: 64px;
  height: 64px;
  border-radius: 14px;
  object-fit: contain;
  border: 1px solid var(--border-light);
  background: white;
}

.company-logo-placeholder {
  width: 64px;
  height: 64px;
  border-radius: 14px;
  background: linear-gradient(135deg, var(--primary) 0%, var(--primary-light) 100%);
  color: white;
  font-size: 28px;
  font-weight: 700;
  display: flex;
  align-items: center;
  justify-content: center;
  text-transform: uppercase;
}

.company-detail {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.company-name {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
}

.company-size {
  font-size: 14px;
  color: var(--text-muted);
  margin: 0;
}

.description {
  font-size: 15px;
  line-height: 1.85;
  color: var(--text-secondary);
  white-space: pre-wrap;
  margin: 0;
}

.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
}

.tag {
  padding: 6px 16px;
  background: var(--primary-bg);
  color: var(--primary);
  border-radius: 8px;
  font-size: 13px;
  font-weight: 500;
  transition: all 0.2s ease;

  &:hover {
    background: var(--primary-light);
    color: white;
  }
}

.action-bar {
  background: white;
  border-radius: 16px;
  padding: 28px 32px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  text-align: right;
}

.apply-btn {
  padding: 14px 48px;
  background: var(--success);
  color: white;
  border: none;
  border-radius: 12px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.25s ease;

  &:hover {
    transform: translateY(-2px);
    box-shadow: var(--shadow-md);
    opacity: 0.95;
  }

  &:active {
    transform: translateY(0);
  }
}

.no-data {
  text-align: center;
  padding: 80px 20px;
  background: white;
  border-radius: 16px;
  box-shadow: var(--shadow-sm);
}

.no-data-icon {
  font-size: 56px;
  margin-bottom: 16px;
}

.no-data p {
  font-size: 16px;
  color: var(--text-secondary);
  margin-bottom: 20px;
}

.back-link {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 11px 26px;
  border: 2px solid var(--primary);
  border-radius: 10px;
  background: transparent;
  color: var(--primary);
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.25s ease;

  &:hover {
    background: var(--primary);
    color: white;
  }
}

.modal-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.45);
  backdrop-filter: blur(4px);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 9999;
  padding: 20px;
}

.modal-content {
  background: white;
  border-radius: 18px;
  width: 520px;
  max-height: 70vh;
  overflow-y: auto;
  box-shadow: var(--shadow-lg);
  
  @media (max-width: 600px) {
    width: 100%;
    max-height: 80vh;
  }
}

.modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 24px 28px 20px;
  border-bottom: 1px solid var(--border-light);
}

.modal-header h3 {
  font-size: 20px;
  color: var(--text-primary);
  margin: 0;
  font-weight: 600;
}

.close-btn {
  padding: 6px;
  border: none;
  background: transparent;
  color: var(--text-muted);
  cursor: pointer;
  border-radius: 8px;
  transition: all 0.2s ease;
  display: flex;
  align-items: center;
  justify-content: center;

  &:hover {
    background: var(--bg-light);
    color: var(--text-primary);
  }
}

.resume-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
  padding: 24px 28px;
}

.resume-item {
  display: flex;
  align-items: center;
  gap: 14px;
  padding: 16px 18px;
  border: 1.5px solid var(--border-color);
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.2s ease;

  &:hover {
    border-color: var(--primary);
    background: var(--primary-bg);
  }

  &.selected {
    border-color: var(--primary);
    background: var(--primary-bg);
    box-shadow: 0 0 0 3px rgba(3, 105, 161, 0.08);
  }
}

.resume-item input[type="radio"] {
  width: 18px;
  height: 18px;
  accent-color: var(--primary);
  cursor: pointer;
  flex-shrink: 0;
}

.resume-info {
  flex: 1;
  min-width: 0;
}

.resume-title {
  font-size: 15px;
  color: var(--text-primary);
  font-weight: 600;
  margin-bottom: 4px;
}

.resume-time {
  font-size: 13px;
  color: var(--text-muted);
  margin: 0;
}

.empty-resume {
  text-align: center;
  padding: 40px 28px;
}

.empty-resume-icon {
  font-size: 48px;
  margin-bottom: 12px;
}

.empty-resume p {
  font-size: 15px;
  color: var(--text-muted);
  margin: 0;
}

.modal-actions {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding: 20px 28px 24px;
  border-top: 1px solid var(--border-light);
}

.cancel-btn,
.confirm-btn {
  padding: 10px 26px;
  border-radius: 10px;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  border: none;
  transition: all 0.2s ease;
}

.cancel-btn {
  background: var(--bg-light);
  color: var(--text-secondary);

  &:hover {
    background: var(--border-light);
    color: var(--text-primary);
  }
}

.confirm-btn {
  background: var(--success);
  color: white;

  &:hover:not(:disabled) {
    opacity: 0.92;
    transform: translateY(-1px);
    box-shadow: var(--shadow-md);
  }

  &:disabled {
    opacity: 0.5;
    cursor: not-allowed;
    
    &:hover {
      transform: none;
      box-shadow: none;
    }
  }
}
</style>
