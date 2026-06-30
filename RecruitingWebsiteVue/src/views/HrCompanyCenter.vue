<template>
  <div class="company-center-layout">
    <aside class="sidebar">
      <button
        v-for="item in menuItems"
        :key="item.key"
        :class="{ active: currentMenu === item.key }"
        @click="switchMenu(item.key)"
      >{{ item.label }}</button>
    </aside>
    <main class="center-content">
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
  { key: 'company', label: '企业信息' },
  { key: 'info', label: 'HR信息' }
]

const currentMenu = ref('company')

function getMenuFromPath(path: string): string {
  if (path.startsWith('/hr/center/info')) return 'info'
  return 'company'
}

const routeMap: Record<string, string> = {
  company: '/hr/center/company',
  info: '/hr/center/info'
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
.company-center-layout {
  display: flex;
  gap: 20px;
  min-height: calc(100vh - 120px);
}

.sidebar {
  width: 180px;
  flex-shrink: 0;
  background: #fff;
  border-radius: 8px;
  padding: 16px 0;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  display: flex;
  flex-direction: column;
}

.sidebar button {
  padding: 14px 24px;
  border: none;
  background: transparent;
  text-align: left;
  font-size: 15px;
  color: #555;
  cursor: pointer;
  transition: all 0.3s;
  border-left: 3px solid transparent;
}

.sidebar button:hover {
  background: #f5f6fa;
  color: #333;
}

.sidebar button.active {
  color: #667eea;
  background: #f0efff;
  border-left-color: #667eea;
  font-weight: 500;
}

.center-content {
  flex: 1;
  background: #fff;
  border-radius: 8px;
  padding: 30px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}
</style>
