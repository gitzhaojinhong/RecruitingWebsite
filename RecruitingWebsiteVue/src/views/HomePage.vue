<template>
  <div class="home-layout">
    <header class="navbar">
      <div class="nav-container">
        <div class="nav-brand">
          <svg class="brand-icon" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <rect width="20" height="14" x="2" y="7" rx="2" ry="2"></rect>
            <path d="M16 21V5a2 2 0 0 0-2-2h-4a2 2 0 0 0-2 2v16"></path>
          </svg>
          <span class="brand-text">招聘平台</span>
        </div>
        
        <nav class="nav-left">
          <button
            :class="{ active: currentTab === 'home' }"
            @click="switchTab('home')"
          >首页</button>
          <button
            :class="{ active: currentTab === 'jobs' }"
            @click="switchTab('jobs')"
          >职位</button>
          <button
            :class="{ active: currentTab === 'companies' }"
            @click="switchTab('companies')"
          >公司</button>
        </nav>

        <div class="nav-right">
          <button
            :class="{ active: currentTab === 'ai-chat' }"
            @click="switchTab('ai-chat')"
          >
            <svg class="btn-icon" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M12 8V4H8"></path>
              <rect width="16" height="12" x="4" y="8" rx="2"></rect>
              <path d="M2 14h2"></path>
              <path d="M20 14h2"></path>
              <path d="M15 13v2"></path>
              <path d="M9 13v2"></path>
            </svg>
            <span>AI 助手</span>
          </button>
          <button
            :class="{ active: currentTab === 'profile' }"
            @click="switchTab('profile')"
          >个人中心</button>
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

const currentTab = ref('home')

function getTabFromPath(path: string): string {
  if (path === '/home/ai-chat') return 'ai-chat'
  if (path.startsWith('/home/profile')) return 'profile'
  if (path.startsWith('/home/jobs')) return 'jobs'
  if (path.startsWith('/home/companies')) return 'companies'
  if (path === '/home' || path === '/home/') return 'home'
  return 'home'
}

const switchTab = (tab: string) => {
  currentTab.value = tab
  const pathMap: Record<string, string> = {
    home: '/home',
    jobs: '/home/jobs',
    companies: '/home/companies',
    profile: '/home/profile',
    'ai-chat': '/home/ai-chat'
  }
  router.push(pathMap[tab])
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
  display: flex;
  align-items: center;
  color: #0369A1;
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
  display: flex;
  align-items: center;
  margin-right: 4px;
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
  display: flex;
  flex-direction: column;

  @media (max-width: 1024px) {
    padding: 20px 16px;
  }
}

.content-area:has(.ai-chat-page) {
  padding: 0;
  max-width: 100%;
  position: relative;
}
</style>
