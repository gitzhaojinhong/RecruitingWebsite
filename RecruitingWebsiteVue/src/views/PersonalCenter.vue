<template>
  <div class="profile-layout">
    <aside class="sidebar">
      <div class="sidebar-header">
        <div class="user-avatar">👤</div>
        <span class="user-label">个人中心</span>
      </div>
      
      <nav class="sidebar-nav">
        <button
          v-for="item in menuItems"
          :key="item.key"
          :class="{ active: currentMenu === item.key }"
          @click="switchMenu(item.key)"
        >
          <span class="menu-icon">{{ item.icon }}</span>
          <span>{{ item.label }}</span>
        </button>
      </nav>
    </aside>

    <main class="profile-content">
      <router-view />
    </main>
  </div>
</template>

<script setup lang="ts">
import { ref, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'

const router = useRouter()
const route = useRoute()

const menuItems = [
  { key: 'info', label: '个人信息', icon: '👤' },
  { key: 'resume', label: '我的简历', icon: '📄' },
  { key: 'delivery', label: '投递记录', icon: '📤' },
  { key: 'interview', label: '面试通知', icon: '📅' }
]

const currentMenu = ref('info')

function getMenuFromPath(path: string): string {
  if (path.startsWith('/home/profile/resume')) return 'resume'
  if (path.startsWith('/home/profile/delivery')) return 'delivery'
  if (path.startsWith('/home/profile/interview')) return 'interview'
  if (path.startsWith('/home/profile/ai-chat')) return 'ai-chat'
  return 'info'
}

const routeMap: Record<string, string> = {
  info: '/home/profile/info',
  resume: '/home/profile/resume',
  delivery: '/home/profile/delivery',
  interview: '/home/profile/interview',
  'ai-chat': '/home/profile/ai-chat'
}

const switchMenu = (key: string) => {
  currentMenu.value = key
  router.push(routeMap[key])
}

watch(() => route.path, (path) => {
  currentMenu.value = getMenuFromPath(path)
}, { immediate: true })
</script>

<style scoped>
.profile-layout {
  display: flex;
  gap: 24px;
  min-height: calc(100vh - 132px);

  @media (max-width: 1024px) {
    flex-direction: column;
    gap: 16px;
  }
}

.sidebar {
  width: 240px;
  flex-shrink: 0;
  background: white;
  border-radius: 16px;
  padding: 20px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  height: fit-content;

  @media (max-width: 1024px) {
    width: 100%;
  }
}

.sidebar-header {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 8px 20px;
  border-bottom: 1px solid var(--border-light);
  margin-bottom: 12px;
}

.user-avatar {
  width: 44px;
  height: 44px;
  background: var(--primary-bg);
  border-radius: 12px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 22px;
  flex-shrink: 0;
}

.user-label {
  font-family: var(--font-heading);
  font-size: 17px;
  font-weight: 600;
  color: var(--text-primary);
}

.sidebar-nav {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.sidebar button {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 13px 16px;
  border: none;
  background: transparent;
  text-align: left;
  font-size: 14px;
  color: var(--text-secondary);
  cursor: pointer;
  transition: all 0.2s ease;
  border-radius: 10px;
  font-weight: 500;

  &:hover {
    background: var(--bg-light);
    color: var(--text-primary);
  }

  &.active {
    color: var(--primary);
    background: var(--primary-bg);
    font-weight: 600;
    
    .menu-icon {
      transform: scale(1.1);
    }
  }
}

.menu-icon {
  font-size: 18px;
  width: 24px;
  text-align: center;
  transition: transform 0.2s ease;
}

.profile-content {
  flex: 1;
  background: white;
  border-radius: 16px;
  padding: 32px;
  box-shadow: var(--shadow-sm);
  border: 1px solid var(--border-light);
  min-height: 400px;

  @media (max-width: 1024px) {
    padding: 24px 20px;
  }
}
</style>
