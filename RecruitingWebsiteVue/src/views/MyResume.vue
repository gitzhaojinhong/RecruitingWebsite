<template>
  <div class="my-resume-page">
    <div class="page-header">
      <h2>我的简历</h2>
      <button class="create-btn" @click="$router.push({ name: 'MyResumeCreate' })">+ 新建简历</button>
    </div>

    <div class="resume-list" v-if="resumeList.length > 0">
      <div
        v-for="item in resumeList"
        :key="item.id"
        class="resume-card"
        @click="goDetail(item)"
      >
        <h3>{{ item.title }}</h3>
        <p class="card-meta">
          创建于 {{ formatDate(item.createdAt) }} · 更新于 {{ formatDate(item.updatedAt) }}
        </p>
      </div>
    </div>

    <div class="empty-tip" v-else-if="!loading">
      <p>暂无简历，点击右上角创建一份吧</p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getMyResumes, type ResumeItem } from '../api/job'

const router = useRouter()

const loading = ref(false)
const resumeList = ref<ResumeItem[]>([])

function formatDate(dateStr: string | undefined) {
  if (!dateStr) return '-'
  return dateStr.substring(0, 10)
}

async function fetchResumes() {
  loading.value = true
  try {
    const res = await getMyResumes()
    if (res.code === 200) {
      resumeList.value = res.data || []
    }
  } finally {
    loading.value = false
  }
}

function goDetail(item: ResumeItem) {
  router.push(`/home/profile/resume/${item.id}`)
}

onMounted(() => {
  fetchResumes()
})
</script>

<style scoped>
.my-resume-page {
  max-width: 750px;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-header h2 {
  font-size: 20px;
  color: #333;
}

.create-btn {
  padding: 8px 20px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  border: none;
  border-radius: 6px;
  font-size: 13px;
  cursor: pointer;
  transition: opacity 0.3s;
}
.create-btn:hover { opacity: 0.85; }

.resume-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.resume-card {
  background: #fff;
  border-radius: 8px;
  padding: 18px 22px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
}
.resume-card:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 16px rgba(0, 0, 0, 0.12);
}
.resume-card h3 {
  font-size: 16px;
  color: #333;
  margin-bottom: 4px;
}
.card-meta {
  font-size: 12px;
  color: #aaa;
}

.empty-tip {
  text-align: center;
  padding: 60px 0;
  color: #aaa;
  font-size: 15px;
}
</style>
