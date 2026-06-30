<template>
  <div class="home-layout">
    <header class="navbar">
      <div class="nav-container">
        <div class="nav-brand">
          <span class="brand-icon">🏢</span>
          <span class="brand-text">HR 管理后台</span>
        </div>

        <nav class="nav-left">
          <button
            :class="{ active: currentTab === 'jobs' }"
            @click="switchTab('jobs')"
          >
            <span class="btn-icon">💼</span>
            岗位管理
          </button>
          <button
            :class="{ active: currentTab === 'applications' }"
            @click="switchTab('applications')"
          >
            <span class="btn-icon">📥</span>
            简历收件箱
          </button>
          <button
            :class="{ active: currentTab === 'interviews' }"
            @click="switchTab('interviews')"
          >
            <span class="btn-icon">📅</span>
            面试管理
          </button>
        </nav>

        <div class="nav-right">
          <button
            :class="{ active: currentTab === 'center' }"
            @click="switchTab('center')"
          >
            <span class="btn-icon">⚙️</span>
            企业中心
          </button>
          <button class="logout-btn" @click="handleLogout">退出登录</button>
        </div>
      </div>
    </header>

    <main class="content-area">
      <router-view />
    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { useUserStore } from '../stores/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const currentTab = ref('jobs')

function getTabFromPath(path: string): string {
  if (path.startsWith('/hr/applications')) return 'applications'
  if (path.startsWith('/hr/interviews')) return 'interviews'
  if (path.startsWith('/hr/center')) return 'center'
  return 'jobs'
}

const switchTab = (tab: string) => {
  currentTab.value = tab
  if (tab === 'jobs') router.push('/hr/jobs')
  if (tab === 'applications') router.push('/hr/applications')
  if (tab === 'interviews') router.push('/hr/interviews')
  if (tab === 'center') router.push('/hr/center')
}

function handleLogout() {
  userStore.logout()
  router.push('/login')
}

watch(() => route.path, (path) => {
  currentTab.value = getTabFromPath(path)
}, { immediate: true })
</script>

<style scoped>
.home-layout {
  display: flex;
  flex-direction: column;
  min-height: 100vh;
  background: var(--bg-light);
}

.navbar {
  position: sticky;
  top: 0;
  z-index: 1000;
  background: var(--bg-white);
  box-shadow: var(--shadow-sm);
  border-bottom: 1px solid var(--border-color);
}

.nav-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 0 32px;
  height: 68px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 40px;

  @media (max-width: 1024px) {
    padding: 0 20px;
    gap: 24px;
    height: 60px;
  }
}

.nav-brand {
  display: flex;
  align-items: center;
  gap: 10px;
  font-family: var(--font-heading);
  font-weight: 600;
  color: var(--primary);
  font-size: 18px;
  flex-shrink: 0;
}

.brand-icon {
  font-size: 24px;
}

.nav-left {
  display: flex;
  gap: 4px;
  flex: 1;
}

.nav-right {
  display: flex;
  align-items: center;
  gap: 8px;
  flex-shrink: 0;
}

.navbar button {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 10px 18px;
  border: none;
  border-radius: 8px;
  background: transparent;
  color: var(--text-secondary);
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease;
  white-space: nowrap;

  &:hover {
    background: var(--bg-light);
    color: var(--text-primary);
  }

  &.active {
    background: var(--primary);
    color: white;

    &:hover {
      background: var(--primary-light);
      color: white;
    }
  }
}

.btn-icon {
  font-size: 15px;
}

.logout-btn {
  padding: 8px 16px !important;
  border: 1.5px solid var(--border-color) !important;
  border-radius: 8px !important;
  background: var(--bg-white) !important;
  color: var(--text-secondary) !important;
  font-size: 13px !important;
  font-weight: 500 !important;

  &:hover {
    background: var(--bg-light) !important;
    border-color: var(--primary) !important;
    color: var(--primary) !important;
  }
}

.content-area {
  flex: 1;
  padding: 32px;
  max-width: 1400px;
  margin: 0 auto;
  width: 100%;

  @media (max-width: 1024px) {
    padding: 20px 16px;
  }
}
</style>
