<template>
  <div class="company-page">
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
            placeholder="搜索公司名称、关键词"
            class="search-input"
            @keyup.enter="handleSearch"
          />
        </div>

        <input
          v-model="queryParams.location"
          type="text"
          placeholder="所在城市"
          class="location-input"
        />

        <select v-model="queryParams.size" class="filter-select">
          <option value="">企业规模</option>
          <option value="0~20人">0~20人</option>
          <option value="20~99人">20~99人</option>
          <option value="100~499人">100~499人</option>
          <option value="500~999人">500~999人</option>
          <option value="1000~9999人">1000~9999人</option>
          <option value="10000+人">10000+人</option>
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

    <div class="company-list" v-if="companyList.length > 0">
      <div
        v-for="company in companyList"
        :key="company.id"
        class="company-card"
        @click="goDetail(company)"
      >
        <div class="card-left">
          <div class="logo-wrapper">
            <img
              v-if="company.logo"
              :src="company.logo"
              class="company-logo"
              alt="公司 logo"
              @error="(e: Event) => (e.target as HTMLImageElement).style.display = 'none'"
            />
            <div v-if="!company.logo" class="logo-placeholder">
              {{ company.name?.charAt(0) }}
            </div>
          </div>
          
          <div class="company-info">
            <h3 class="company-name">{{ company.name }}</h3>
            <p class="company-meta">
              <span class="meta-tag">{{ company.companyTag }}</span>
              <span class="separator">·</span>
              <span>{{ company.size }}</span>
              <span class="separator">·</span>
              <span class="location-text">
                <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                  <path d="M20 10c0 6-8 12-8 12s-8-6-8-12a8 8 0 0 1 16 0Z"></path>
                  <circle cx="12" cy="10" r="3"></circle>
                </svg>
                {{ company.address }}
              </span>
            </p>
          </div>
        </div>

        <div class="card-arrow">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
            <polyline points="9 18 15 12 9 6"></polyline>
          </svg>
        </div>
      </div>
    </div>

    <div class="empty-state" v-else-if="!loading && searched">
      <div class="empty-icon">🏢</div>
      <p>暂无符合条件的公司</p>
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
import { searchCompanies, type CompanySearchParams, type CompanyItem } from '../api/company'
import { saveJobData } from '../stores/jobState'

const router = useRouter()

const loading = ref(false)
const searched = ref(false)
const companyList = ref<CompanyItem[]>([])
const total = ref(0)
const pages = ref(0)

const queryParams = reactive<CompanySearchParams>({
  pageNum: 1,
  pageSize: 10,
  keyword: '',
  location: '',
  size: ''
})

async function fetchCompanies() {
  loading.value = true
  try {
    const res = await searchCompanies({ ...queryParams })
    if (res.code === 200) {
      companyList.value = res.data.list || []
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
  fetchCompanies()
}

function handleReset() {
  queryParams.keyword = ''
  queryParams.location = ''
  queryParams.size = ''
  queryParams.pageNum = 1
  fetchCompanies()
}

function changePage(page: number) {
  queryParams.pageNum = page
  fetchCompanies()
}

function goDetail(company: CompanyItem) {
  saveJobData(company)
  router.push(`/home/companies/${company.id}`)
}

onMounted(() => {
  fetchCompanies()
})
</script>

<style scoped>
.company-page {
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
  min-width: 140px;

  &:focus {
    border-color: var(--primary);
    box-shadow: 0 0 0 3px rgba(3, 105, 161, 0.08);
  }

  @media (max-width: 768px) {
    min-width: 120px;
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

.company-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.company-card {
  display: flex;
  align-items: center;
  justify-content: space-between;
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

    .card-arrow {
      opacity: 1;
      transform: translateX(4px);
    }
  }
}

.card-left {
  display: flex;
  align-items: center;
  gap: 18px;
  flex: 1;
  min-width: 0;
}

.logo-wrapper {
  position: relative;
  flex-shrink: 0;
}

.company-logo {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  object-fit: contain;
  border: 1px solid var(--border-light);
  background: white;
}

.logo-placeholder {
  width: 60px;
  height: 60px;
  border-radius: 12px;
  background: linear-gradient(135deg, var(--primary) 0%, var(--primary-light) 100%);
  color: white;
  font-size: 26px;
  font-weight: 700;
  display: flex;
  align-items: center;
  justify-content: center;
  text-transform: uppercase;
}

.company-info {
  display: flex;
  flex-direction: column;
  gap: 8px;
  flex: 1;
  min-width: 0;
}

.company-name {
  font-size: 18px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0;
}

.company-meta {
  font-size: 13px;
  color: var(--text-muted);
  display: flex;
  align-items: center;
  gap: 8px;
  flex-wrap: wrap;
  margin: 0;
}

.meta-tag {
  color: var(--text-secondary);
  font-weight: 500;
}

.separator {
  color: var(--border-color);
}

.location-text {
  display: inline-flex;
  align-items: center;
  gap: 4px;

  svg {
    opacity: 0.7;
  }
}

.card-arrow {
  color: var(--text-muted);
  opacity: 0;
  transition: all 0.25s ease;
  flex-shrink: 0;
  margin-left: 16px;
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
