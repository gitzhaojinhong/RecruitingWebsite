<template>
  <div class="detail-page">
    <div class="page-header">
      <button class="back-btn" @click="goBack">← 返回通知列表</button>
      <h2>面试通知详情</h2>
    </div>

    <div v-if="detail" class="detail-container">
      <div class="info-section">
        <h4 class="section-title">岗位信息</h4>
        <div class="info-grid">
          <div class="info-item"><span class="label">应聘岗位：</span><strong>{{ detail.job?.title || '-' }}</strong></div>
          <div class="info-item"><span class="label">面试公司：</span><strong>{{ detail.company?.name || '-' }}</strong></div>
        </div>
      </div>

      <div class="info-section">
        <h4 class="section-title">面试安排</h4>
        <div class="info-grid">
          <div class="info-item full-width">
            <span class="label">⏰ 面试时间：</span>
            <span class="value highlight">{{ formatDate(detail.interviewTime) }}</span>
          </div>
          <div class="info-item full-width">
            <span class="label">📍 面试地点：</span>
            <span class="value">{{ detail.interviewLocation || '-' }}</span>
          </div>
          <div class="info-item">
            <span class="label">👤 联系人：</span>
            <span class="value">{{ detail.contactPerson || '-' }}</span>
          </div>
          <div class="info-item">
            <span class="label">📞 联系电话：</span>
            <span class="value">{{ detail.contactPhone || '-' }}</span>
          </div>
        </div>
      </div>

      <div class="info-section" v-if="detail.comment">
        <h4 class="section-title">备注信息</h4>
        <p class="comment-text">{{ detail.comment }}</p>
      </div>

      <div class="status-row">
        <span class="label">当前状态：</span>
        <span :class="['status-badge', statusClass(detail.status)]">{{ detail.statusText || statusText(detail.status) }}</span>
      </div>

      <div class="action-bar" v-if="canOperate">
        <button class="confirm-btn" @click="handleConfirm" :disabled="submitting">
          {{ submitting ? '处理中...' : '确认参加' }}
        </button>
        <button class="abandon-btn" @click="handleAbandon" :disabled="submitting">
          放弃参加
        </button>
      </div>

      <div class="action-bar disabled-hint" v-else>
        <span class="hint-text">{{ disabledHint }}</span>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { confirmInterview, type InterviewItem } from '../api/profile'
import { abandonInterview } from '../api/interview'
import { showMessage } from '../utils/message'

const route = useRoute()
const router = useRouter()
const detail = ref<InterviewItem | null>(null)
const submitting = ref(false)

function formatDate(str: string | undefined) {
  if (!str) return '-'
  return str.replace('T', ' ').substring(0, 16)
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

const canOperate = computed(() => {
  return detail.value?.status === 0 || detail.value?.status === null
})

const disabledHint = computed(() => {
  const s = detail.value?.status
  if (s === 1) return '您已确认参加此面试'
  if (s === 2) return '您已放弃参加此面试'
  if (s === 3) return '恭喜！您已通过此次面试'
  if (s === 4) return '很遗憾，您未通过此次面试'
  return ''
})

function initData() {
  try {
    const data = route.query.data as string
    if (data) {
      detail.value = JSON.parse(data)
    }
  } catch {}
}

function goBack() {
  router.push({ name: 'InterviewNotice' })
}

async function handleConfirm() {
  if (!detail.value) return
  submitting.value = true
  try {
    const res = await confirmInterview(detail.value.id)
    if (res.code === 200) {
      showMessage('确认成功', 'success')
      detail.value.status = 1
    }
  } finally {
    submitting.value = false
  }
}

async function handleAbandon() {
  if (!detail.value) return
  submitting.value = true
  try {
    const res = await abandonInterview(detail.value.id)
    if (res.code === 200) {
      showMessage('已放弃参加', 'warning')
      detail.value.status = 2
    }
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  initData()
})
</script>

<style scoped>
.detail-page {
  max-width: 800px;
}

.page-header {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 24px;
}

.back-btn {
  padding: 8px 18px;
  border: 1px solid #ddd;
  border-radius: 6px;
  background: #fff;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}
.back-btn:hover { border-color: #667eea; color: #667eea; }

.page-header h2 {
  font-size: 22px;
  color: #333;
  margin: 0;
}

.detail-container {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  padding: 28px 30px;
}

.info-section {
  margin-bottom: 24px;
}

.section-title {
  font-size: 16px;
  color: #333;
  font-weight: 600;
  margin-bottom: 14px;
  padding-bottom: 10px;
  border-bottom: 1px solid #f0f0f0;
}

.info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px;
}

.info-item {
  font-size: 14px;
  color: #555;
}
.info-item.full-width {
  grid-column: 1 / -1;
}
.info-item .label {
  color: #999;
  font-size: 13px;
}
.info-item .value {
  color: #444;
}
.info-item .value.highlight {
  color: #ff6b35;
  font-weight: 600;
  font-size: 15px;
}

.comment-text {
  font-size: 14px;
  color: #555;
  line-height: 1.7;
  padding: 12px 16px;
  background: #fafbfc;
  border-radius: 6px;
  border: 1px solid #f0f0f0;
}

.status-row {
  display: flex;
  align-items: center;
  gap: 10px;
  padding: 16px 0;
  border-top: 1px solid #f0f0f0;
  margin-top: 10px;
}
.status-row .label {
  font-size: 14px;
  color: #999;
}

.status-badge {
  padding: 4px 14px;
  border-radius: 4px;
  font-size: 13px;
  font-weight: 500;
}
.status-wait { background: #fff7e6; color: #fa8c16; }
.status-confirm { background: #f6ffed; color: #52c41a; }
.status-abandon { background: #f5f5f5; color: #999; }
.status-pass { background: #e6fffb; color: #13c2c2; }
.status-fail { background: #fff1f0; color: #ff4d4f; }

.action-bar {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  padding-top: 20px;
  border-top: 1px solid #f0f0f0;
  margin-top: 10px;
}

.confirm-btn, .abandon-btn {
  padding: 10px 28px;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: opacity 0.3s;
}
.confirm-btn {
  background: linear-gradient(135deg, #52c41a 0%, #389e0d 100%);
  color: #fff;
}
.abandon-btn {
  background: #f5f5f5;
  color: #666;
  border: 1px solid #ddd;
}
.abandon-btn:hover { background: #eee; }
.confirm-btn:hover:not(:disabled) { opacity: 0.85; }
.confirm-btn:disabled, .abandon-btn:disabled { opacity: 0.6; cursor: not-allowed; }

.disabled-hint {
  justify-content: center;
}
.hint-text {
  font-size: 13px;
  color: #aaa;
}
</style>
