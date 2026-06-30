<template>
  <div class="ai-chat-page">
    <!-- Header -->
    <header class="chat-header">
      <div class="header-left">
        <div class="bot-avatar">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M12 8V4H8"></path>
            <rect width="16" height="12" x="4" y="8" rx="2"></rect>
            <path d="M2 14h2"></path>
            <path d="M20 14h2"></path>
            <path d="M15 13v2"></path>
            <path d="M9 13v2"></path>
          </svg>
        </div>
        <span class="bot-name">AI 智能助手</span>
        <span class="status-badge">在线</span>
      </div>
      <button class="clear-btn" @click="clearMessages" :disabled="messages.length === 0">
        <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <path d="M3 6h18"></path>
          <path d="M19 6v14c0 1-1 2-2 2H7c-1 0-2-1-2-2V6"></path>
          <path d="M8 6V4c0-1 1-2 2-2h4c1 0 2 1 2 2v2"></path>
        </svg>
        清空
      </button>
    </header>

    <!-- Tools -->
    <div class="tools-area">
      <div class="tool-inputs">
        <div class="tool-input-item">
          <label>岗位名称</label>
          <input v-model="jobTitle" type="text" placeholder="输入岗位名称，如：Java开发工程师" />
        </div>
        <div class="tool-input-item">
          <label>选择简历</label>
          <select v-model="selectedResumeId" :disabled="resumeList.length === 0">
            <option value="">请选择简历</option>
            <option v-for="r in resumeList" :key="r.id" :value="r.id">{{ r.title }}</option>
          </select>
        </div>
      </div>
      <div class="tool-actions">
        <button class="tool-btn preview-btn" @click="showResumePreview" :disabled="!selectedResumeId">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M15 2H6a2 2 0 0 0-2 2v16a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V7z"/><polyline points="15 2 15 8 21 8"/><line x1="16" y1="13" x2="8" y2="13"/><line x1="16" y1="17" x2="8" y2="17"/><polyline points="10 9 9 9 8 9"/></svg>
          预览简历
        </button>
        <button class="tool-btn match-btn" @click="startMatch" :disabled="!selectedResumeId || !jobTitle.trim() || loading">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M22 11.08V12a10 10 0 1 1-5.93-9.14"/><polyline points="22 4 12 14.01 9 11.01"/></svg>
          AI 职能匹配度分析
        </button>
        <button class="tool-btn interview-btn" @click="startInterview" :disabled="!selectedResumeId || !jobTitle.trim() || loading">
          <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M21 15a2 2 0 0 1-2 2H7l-4 4V5a2 2 0 0 1 2-2h14a2 2 0 0 1 2 2z"/></svg>
          AI 生成面试题
        </button>
      </div>
    </div>

    <!-- Messages -->
    <div class="messages-area" ref="msgContainerRef">
      <!-- Welcome -->
      <div v-if="messages.length === 0 && !showCursor" class="welcome-section">
        <div class="welcome-content">
          <h2>你好，我是 AI 助手</h2>
          <p>我可以帮你解答求职相关问题，包括简历优化、面试技巧、职业规划等</p>
          
          <div class="suggestions">
            <button v-for="(item, i) in suggestions" :key="i" @click="sendQuick(item.text)">
              <span class="sug-icon">{{ item.icon }}</span>
              {{ item.label }}
            </button>
          </div>
        </div>
      </div>

      <!-- Messages List -->
      <div v-else class="messages-list">
        <div
          v-for="(msg, idx) in messages"
          :key="idx"
          :class="['msg-row', msg.role]"
        >
          <div class="msg-avatar" :class="msg.role">
            <template v-if="msg.role === 'user'">
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                <path d="M19 21v-2a4 4 0 0 0-4-4H9a4 4 0 0 0-4 4v2"></path>
                <circle cx="12" cy="7" r="4"></circle>
              </svg>
            </template>
            <template v-else>
              <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                <path d="M12 8V4H8"></path>
                <rect width="16" height="12" x="4" y="8" rx="2"></rect>
                <path d="M2 14h2"></path>
                <path d="M20 14h2"></path>
                <path d="M15 13v2"></path>
                <path d="M9 13v2"></path>
              </svg>
            </template>
          </div>
          <div class="msg-body">
            <div :class="['bubble', msg.role]" :style="msg.role === 'assistant' ? 'color:#1f2937;white-space:pre-wrap' : ''">
              {{ msg.content }}
            </div>
            <span class="msg-time">{{ msg.time }}</span>
          </div>
        </div>

        <!-- Typing -->
        <div v-if="showCursor" class="msg-row assistant">
          <div class="msg-avatar assistant">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M12 8V4H8"></path>
              <rect width="16" height="12" x="4" y="8" rx="2"></rect>
              <path d="M2 14h2"></path>
              <path d="M20 14h2"></path>
              <path d="M15 13v2"></path>
              <path d="M9 13v2"></path>
            </svg>
          </div>
          <div class="msg-body">
            <div class="bubble assistant typing">
              <span class="dot"></span><span class="dot"></span><span class="dot"></span>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- Input -->
    <div class="input-area">
      <div class="input-box">
        <textarea
          ref="inputRef"
          v-model="inputText"
          placeholder="输入你的问题... (Enter 发送)"
          rows="1"
          @keydown="handleKeydown"
          @input="autoResize"
          :disabled="loading"
        ></textarea>
        <button 
          class="send-btn" 
          @click="handleSend" 
          :disabled="!inputText.trim() || loading"
          :class="{ ready: inputText.trim() && !loading }"
        >
          <svg v-if="!loading" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
            <path d="m22 2-7 20-4-9-9-4Z"></path>
            <path d="M22 2 11 13"></path>
          </svg>
          <svg v-else class="spin" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round">
            <path d="M21 12a9 9 0 1 1-6.219-8.56"></path>
          </svg>
        </button>
      </div>
    </div>

    <!-- Resume Preview Modal -->
    <div v-if="showPreviewModal" class="preview-modal" @click.self="closeResumePreview">
      <div class="preview-modal-content">
        <div class="preview-modal-header">
          <h3>{{ selectedResume?.title }}</h3>
          <button class="close-btn" @click="closeResumePreview">
            <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><line x1="18" y1="6" x2="6" y2="18"/><line x1="6" y1="6" x2="18" y2="18"/></svg>
          </button>
        </div>
        <div class="preview-modal-body" v-if="selectedResume?.content">
          <div class="resume-preview">
            <div class="preview-section basic-info">
              <div class="info-header">
                <h2>{{ selectedResume.content.name }}</h2>
                <span class="info-meta">{{ selectedResume.content.gender }} · {{ selectedResume.content.age }}岁</span>
              </div>
              <div class="info-contact">
                <span>{{ selectedResume.content.phone }}</span>
                <span>{{ selectedResume.content.email }}</span>
              </div>
            </div>

            <div class="preview-section" v-if="selectedResume.content.skills?.length">
              <h4>技能特长</h4>
              <div class="skills-list">
                <span v-for="skill in selectedResume.content.skills" :key="skill" class="skill-tag">{{ skill }}</span>
              </div>
            </div>

            <div class="preview-section" v-if="selectedResume.content.education">
              <h4>教育背景</h4>
              <div class="timeline-item">
                <div class="timeline-header">
                  <span class="timeline-title">{{ selectedResume.content.education.school }}</span>
                  <span class="timeline-time">{{ selectedResume.content.education.startDate }} - {{ selectedResume.content.education.endDate }}</span>
                </div>
                <p>{{ selectedResume.content.education.major }} · {{ selectedResume.content.education.degree }}</p>
              </div>
            </div>

            <div class="preview-section" v-if="selectedResume.content.workExperience?.length">
              <h4>工作经历</h4>
              <div class="timeline-item" v-for="(exp, idx) in selectedResume.content.workExperience" :key="idx">
                <div class="timeline-header">
                  <span class="timeline-title">{{ exp.company }} - {{ exp.position }}</span>
                  <span class="timeline-time">{{ exp.startDate }} - {{ exp.endDate }}</span>
                </div>
                <p>{{ exp.description }}</p>
              </div>
            </div>

            <div class="preview-section" v-if="selectedResume.content.projectExperience?.length">
              <h4>项目经验</h4>
              <div class="timeline-item" v-for="(project, idx) in selectedResume.content.projectExperience" :key="idx">
                <div class="timeline-header">
                  <span class="timeline-title">{{ project.name }} ({{ project.role }})</span>
                  <span class="timeline-time">{{ project.startDate }} - {{ project.endDate }}</span>
                </div>
                <p>{{ project.description }}</p>
              </div>
            </div>

            <div class="preview-section" v-if="selectedResume.content.selfEvaluation">
              <h4>自我评价</h4>
              <p>{{ selectedResume.content.selfEvaluation }}</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, nextTick, onMounted } from 'vue'
import { useUserStore } from '../stores/user'
import { getMyResumes, type ResumeItem } from '../api/job'

interface Message {
  role: 'user' | 'assistant'
  content: string
  time: string
}

const userStore = useUserStore()

const messages = ref<Message[]>([])
const inputText = ref('')
const loading = ref(false)
const msgContainerRef = ref<HTMLElement | null>(null)
const inputRef = ref<HTMLTextAreaElement | null>(null)

// 简历相关
const resumeList = ref<ResumeItem[]>([])
const selectedResumeId = ref<number | ''>('')
const jobTitle = ref('')
const showPreviewModal = ref(false)

const selectedResume = computed(() => {
  return resumeList.value.find(r => r.id === selectedResumeId.value)
})

const suggestions = [
  { icon: '📝', text: '帮我写一份Java开发工程师的简历', label: '帮我写一份简历' },
  { icon: '🎤', text: '面试时如何自我介绍？', label: '面试自我介绍技巧' },
  { icon: '📚', text: '如何准备技术面试？', label: '技术面试准备' }
]

const showCursor = computed(() => {
  if (!loading.value) return false
  const last = messages.value[messages.value.length - 1]
  if (!last || last.role !== 'assistant') return true
  return false
})

function getTime(): string {
  const now = new Date()
  return `${String(now.getHours()).padStart(2, '0')}:${String(now.getMinutes()).padStart(2, '0')}`
}

function renderMd(text: string): string {
  if (!text) return ''
  let s = text
  s = s.replace(/&/g, '&amp;')
  s = s.replace(/</g, '&lt;')
  s = s.replace(/>/g, '&gt;')
  s = s.replace(/```([\s\S]*?)```/g, (_, code) => '<pre style="background:#1e293b;color:#e2e8f0;padding:12px;border-radius:8px;margin:8px 0;overflow-x:auto;font-size:13px"><code>' + code.trim().replace(/</g,'&lt;').replace(/>/g,'&gt;') + '</code></pre>')
  s = s.replace(/\*\*([^*]+)\*\*/g, '<strong>$1</strong>')
  s = s.replace(/`([^`\n]+)`/g, '<code style="background:#f1f5f9;padding:2px 6px;border-radius:4px;font-size:13px">$1</code>')
  
  const lines = s.split('\n')
  const out: string[] = []
  for (const line of lines) {
    const t = line.trim()
    if (!t) { out.push('<br>'); continue }
    if (/^#{1,4} /.test(t)) { out.push('<div style="font-weight:600;font-size:15px;margin:14px 0 8px;color:#111827">' + t.replace(/^#+ /,'') + '</div>'); continue }
    const li = /^[-*]\s+(.+)$/.exec(t)
    if (li) { out.push('<div style="margin:3px 0;padding-left:16px;color:#374151">• ' + li[1] + '</div>'); continue }
    out.push('<div style="margin:3px 0;color:#374151;line-height:1.7">' + t + '</div>')
  }
  return out.join('\n')
}

function scrollToBottom() {
  nextTick(() => {
    if (msgContainerRef.value) {
      msgContainerRef.value.scrollTop = msgContainerRef.value.scrollHeight
    }
  })
}

function autoResize() {
  if (inputRef.value) {
    inputRef.value.style.height = 'auto'
    inputRef.value.style.height = Math.min(inputRef.value.scrollHeight, 120) + 'px'
  }
}

function sendQuick(text: string) {
  inputText.value = text
  handleSend()
}

function clearMessages() {
  messages.value = []
}

async function handleSend() {
  const text = inputText.value.trim()
  if (!text || loading.value) return

  messages.value.push({ role: 'user', content: text, time: getTime() })
  inputText.value = ''
  autoResize()
  scrollToBottom()

  loading.value = true

  try {
    await streamChat(text)
  } catch (e: any) {
    messages.value.push({ role: 'assistant', content: e.message || '请求失败，请稍后重试', time: getTime() })
    scrollToBottom()
  } finally {
    loading.value = false
  }
}

async function streamChat(message: string) {
  const token = userStore.token

  const response = await fetch(`/ai/chat?message=${encodeURIComponent(message)}`, {
    method: 'GET',
    headers: { 'Authorization': token, 'Accept': 'text/event-stream', 'Cache-Control': 'no-cache' }
  })

  if (!response.ok) throw new Error(`服务器错误 (${response.status})`)

  const reader = response.body?.getReader()
  if (!reader) throw new Error('无法读取响应流')

  const decoder = new TextDecoder()
  let fullText = ''
  let buffer = ''
  let msgAdded = false
  let idx = -1

  try {
    while (true) {
      const { done, value } = await reader.read()
      if (done) break
      buffer += decoder.decode(value, { stream: true })
      const parts = buffer.split('\n')
      buffer = parts.pop() || ''

      for (const part of parts) {
        const t = part.trim()
        if (!t || !t.startsWith('data:')) continue
        const d = t.slice(5).trim()
        if (d === '[DONE]' || !d) continue
        fullText += d

        if (!msgAdded) {
          messages.value.push({ role: 'assistant', content: fullText, time: getTime() })
          idx = messages.value.length - 1
          msgAdded = true
        } else {
          messages.value[idx].content = fullText
        }
        scrollToBottom()
      }
    }

    buffer += decoder.decode(undefined, { stream: false })
    if (buffer) {
      for (const part of buffer.split('\n')) {
        const t = part.trim()
        if (!t || !t.startsWith('data:')) continue
        const d = t.slice(5).trim()
        if (d === '[DONE]' || !d) continue
        fullText += d
      }
      if (msgAdded) messages.value[idx].content = fullText
      else if (fullText) messages.value.push({ role: 'assistant', content: fullText, time: getTime() })
      scrollToBottom()
    }
  } finally {
    reader.releaseLock()
  }

  if (!fullText.trim()) {
    if (msgAdded) messages.value[idx].content = '(无回复内容)'
    else messages.value.push({ role: 'assistant', content: '(无回复内容)', time: getTime() })
  }
}

function handleKeydown(e: KeyboardEvent) {
  if (e.key === 'Enter' && !e.shiftKey) {
    e.preventDefault()
    handleSend()
  }
}

onMounted(() => {
  scrollToBottom()
  fetchResumes()
})

async function fetchResumes() {
  try {
    const res = await getMyResumes()
    if (res.code === 200) {
      resumeList.value = res.data || []
    }
  } catch (e) {
    console.error('获取简历列表失败', e)
  }
}

function showResumePreview() {
  if (selectedResumeId.value) {
    showPreviewModal.value = true
  }
}

function closeResumePreview() {
  showPreviewModal.value = false
}

function getSelectedResumeContent(): string {
  const resume = resumeList.value.find(r => r.id === selectedResumeId.value)
  if (!resume || !resume.content) return ''
  return formatResumeContent(resume.content)
}

function formatResumeContent(content: any): string {
  if (typeof content === 'string') return content
  try {
    return JSON.stringify(content, null, 2)
  } catch {
    return String(content)
  }
}

async function startMatch() {
  if (!selectedResumeId.value || !jobTitle.value.trim()) return
  const resumeContent = getSelectedResumeContent()
  const prompt = `你是一个专业的HR招聘助手。请根据以下简历内容和岗位要求，进行职能匹配度分析：

## 简历内容：
${formatResumeContent(resumeContent)}

## 岗位名称：
${jobTitle.value.trim()}

## 分析要求：
1. 从专业技能匹配度、工作经验匹配度、学历匹配度等维度综合打分（0-100分）
2. 给出一段客观的初筛建议（50字以内）

请严格按以下格式回复（不要添加其他内容）：
匹配度评分：{分数}分
初筛建议：{建议内容}`

  messages.value.push({ role: 'user', content: `【AI职能匹配度分析】\n岗位：${jobTitle.value.trim()}\n简历：${resumeList.value.find(r => r.id === selectedResumeId.value)?.title}`, time: getTime() })
  loading.value = true
  try {
    await streamChat(prompt)
  } catch (e: any) {
    messages.value.push({ role: 'assistant', content: e.message || '请求失败，请稍后重试', time: getTime() })
    scrollToBottom()
  } finally {
    loading.value = false
  }
}

async function startInterview() {
  if (!selectedResumeId.value || !jobTitle.value.trim()) return
  const resumeContent = getSelectedResumeContent()
  const prompt = `你是一个专业的面试官助手。请根据以下简历盲区和岗位要求，生成5道定制化结构化面试问题及标准答案。

## 简历内容：
${formatResumeContent(resumeContent)}

## 岗位名称：
${jobTitle.value.trim()}

## 生成要求：
针对简历中存在的不足和岗位核心能力要求，生成5道结构化面试问题，每道题需包含：
- 题目
- 考察目的
- 标准答案要点

请严格按以下格式回复（每道题之间用分隔线隔开，不要添加其他内容）：
---
第1题：{题目}
考察目的：{考察目的}
标准答案：{答案要点}
---
第2题：{题目}
考察目的：{考察目的}
标准答案：{答案要点}
---
第3题：{题目}
考察目的：{考察目的}
标准答案：{答案要点}
---
第4题：{题目}
考察目的：{考察目的}
标准答案：{答案要点}
---
第5题：{题目}
考察目的：{考察目的}
标准答案：{答案要点}`

  messages.value.push({ role: 'user', content: `【AI生成面试题】\n岗位：${jobTitle.value.trim()}\n简历：${resumeList.value.find(r => r.id === selectedResumeId.value)?.title}`, time: getTime() })
  loading.value = true
  try {
    await streamChat(prompt)
  } catch (e: any) {
    messages.value.push({ role: 'assistant', content: e.message || '请求失败，请稍后重试', time: getTime() })
    scrollToBottom()
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.ai-chat-page {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  display: flex;
  flex-direction: column;
  background: #ffffff;
}

/* Tools */
.tools-area {
  padding: 12px 24px 14px;
  border-bottom: 1px solid #f0f0f0;
  background: linear-gradient(to bottom, #ffffff, #fafafa);
  flex-shrink: 0;
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.tool-inputs {
  display: flex;
  gap: 16px;
  align-items: flex-end;
}

.tool-input-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
  flex: 1;
  max-width: 280px;
}

.tool-input-item label {
  font-size: 12px;
  color: #9ca3af;
  font-weight: 500;
}

.tool-input-item input,
.tool-input-item select {
  padding: 9px 12px;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  font-size: 13.5px;
  color: #374151;
  background: white;
  outline: none;
  transition: all 0.2s;
  -webkit-appearance: none;
  appearance: none;
}

.tool-input-item select {
  background-image: url("data:image/svg+xml,%3Csvg xmlns='http://www.w3.org/2000/svg' width='12' height='12' viewBox='0 0 24 24' fill='none' stroke='%239ca3af' stroke-width='2' stroke-linecap='round' stroke-linejoin='round'%3E%3Cpolyline points='6 9 12 15 18 9'%3E%3C/polyline%3E%3C/svg%3E");
  background-repeat: no-repeat;
  background-position: right 10px center;
  padding-right: 30px;
}

.tool-input-item select option {
  background: white;
  color: #374151;
  padding: 8px 12px;
}

.tool-input-item input:focus,
.tool-input-item select:focus {
  border-color: #0EA5E9;
  box-shadow: 0 0 0 2px rgba(14, 165, 233, 0.1);
}

.tool-input-item input:disabled,
.tool-input-item select:disabled {
  background: #f9fafb;
  cursor: not-allowed;
  color: #9ca3af;
}

.tool-actions {
  display: flex;
  gap: 10px;
}

.tool-btn {
  display: inline-flex;
  align-items: center;
  gap: 6px;
  padding: 8px 16px;
  border: none;
  border-radius: 10px;
  font-size: 13.5px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;
}

.match-btn {
  background: linear-gradient(135deg, #059669 0%, #10b981 100%);
  color: white;
}

.match-btn:hover:not(:disabled) {
  opacity: 0.9;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(5, 150, 105, 0.25);
}

.preview-btn {
  background: #e0f2fe;
  color: #0369A1;
}

.preview-btn:hover:not(:disabled) {
  background: #bae6fd;
  transform: translateY(-1px);
}

.interview-btn {
  background: linear-gradient(135deg, #7c3aed 0%, #a78bfa 100%);
  color: white;
}

.interview-btn:hover:not(:disabled) {
  opacity: 0.9;
  transform: translateY(-1px);
  box-shadow: 0 4px 12px rgba(124, 58, 237, 0.25);
}

.tool-btn:disabled {
  opacity: 0.4;
  cursor: not-allowed;
  transform: none;
  box-shadow: none;
}

/* Header */
.chat-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 24px;
  border-bottom: 1px solid #e5e7eb;
  background: #fafafa;
  flex-shrink: 0;
}

.header-left {
  display: flex;
  align-items: center;
  gap: 10px;
}

.bot-avatar {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  background: linear-gradient(135deg, #0369A1 0%, #0EA5E9 100%);
  color: white;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 2px 8px rgba(3, 105, 161, 0.25);
}

.bot-name {
  font-size: 15px;
  font-weight: 600;
  color: #111827;
}

.status-badge {
  font-size: 11px;
  padding: 2px 8px;
  border-radius: 10px;
  background: #dcfce7;
  color: #166534;
  font-weight: 500;
}

.clear-btn {
  display: inline-flex;
  align-items: center;
  gap: 5px;
  padding: 6px 12px;
  border: 1px solid #e5e7eb;
  border-radius: 8px;
  background: white;
  color: #6b7280;
  font-size: 12.5px;
  cursor: pointer;
  transition: all 0.2s;

  &:hover:not(:disabled) {
    border-color: #ef4444;
    color: #ef4444;
    background: #fef2f2;
  }

  &:disabled {
    opacity: 0.4;
    cursor: not-allowed;
  }
}

/* Messages Area */
.messages-area {
  flex: 1;
  overflow-y: auto;
  padding: 24px;

  &::-webkit-scrollbar { width: 5px; }
  &::-webkit-scrollbar-track { background: transparent; }
  &::-webkit-scrollbar-thumb { background: #d1d5db; border-radius: 3px; }
}

/* Welcome */
.welcome-section {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100%;
}

.welcome-content {
  max-width: 520px;
  text-align: center;
}

.welcome-content h2 {
  font-size: 24px;
  font-weight: 700;
  color: #111827;
  margin: 0 0 10px;
}

.welcome-content p {
  font-size: 14.5px;
  color: #6b7280;
  line-height: 1.65;
  margin: 0 0 28px;
}

.suggestions {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(160px, 1fr));
  gap: 10px;
}

.suggestions button {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px 16px;
  border: 1.5px solid #e5e7eb;
  border-radius: 10px;
  background: white;
  color: #374151;
  font-size: 13.5px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s;

  &:hover {
    border-color: #0369A1;
    color: #0369A1;
    background: #f0f9ff;
    transform: translateY(-1px);
    box-shadow: 0 4px 12px rgba(3, 105, 161, 0.1);
  }
}

.sug-icon { font-size: 17px; }

/* Messages */
.messages-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.msg-row {
  display: flex;
  gap: 10px;
  max-width: 80%;

  &.user { align-self: flex-end; flex-direction: row-reverse; }
  &.assistant { align-self: flex-start; }
}

.msg-avatar {
  width: 32px;
  height: 32px;
  border-radius: 9px;
  display: flex;
  align-items: center;
  justify-content: center;
  flex-shrink: 0;
  color: white;

  &.user { background: linear-gradient(135deg, #0369A1 0%, #0EA5E9 100%); }
  &.assistant { background: linear-gradient(135deg, #64748B 0%, #94A3B8 100%); }
}

.msg-body {
  display: flex;
  flex-direction: column;
  gap: 4px;
}

.user .msg-body { align-items: flex-end; }

.bubble {
  padding: 11px 15px;
  border-radius: 14px;
  font-size: 14px;
  line-height: 1.65;
  word-break: break-word;
}

.user .bubble {
  background: linear-gradient(135deg, #0369A1 0%, #0EA5E9 100%);
  color: white;
  border-bottom-right-radius: 4px;
}

.assistant .bubble {
  background: #f3f4f6;
  color: #1f2937;
  border-bottom-left-radius: 4px;
  border: 1px solid #e5e7eb;
}

.msg-time {
  font-size: 11px;
  color: #9ca3af;
  padding: 0 4px;
}

/* Typing */
.typing {
  display: flex;
  align-items: center;
  gap: 4px;
  padding: 14px 18px !important;
}

.dot {
  width: 6px;
  height: 6px;
  border-radius: 50%;
  background: #9ca3af;
  animation: bounce 1.4s infinite ease-in-out;

  &:nth-child(1) { animation-delay: 0s; }
  &:nth-child(2) { animation-delay: 0.2s; }
  &:nth-child(3) { animation-delay: 0.4s; }
}

@keyframes bounce {
  0%, 60%, 100% { transform: translateY(0); opacity: 0.35; }
  30% { transform: translateY(-6px); opacity: 1; }
}

/* Input */
.input-area {
  padding: 16px 24px 20px;
  border-top: 1px solid #e5e7eb;
  background: #fafafa;
  flex-shrink: 0;
}

.input-box {
  display: flex;
  gap: 10px;
  align-items: flex-end;
  background: white;
  border: 2px solid #e5e7eb;
  border-radius: 14px;
  padding: 8px 8px 8px 16px;
  transition: all 0.2s;

  &:focus-within {
    border-color: #0369A1;
    box-shadow: 0 0 0 3px rgba(3, 105, 161, 0.08);
  }
}

.input-box textarea {
  flex: 1;
  border: none;
  background: transparent;
  font-size: 14.5px;
  line-height: 1.5;
  resize: none;
  outline: none;
  font-family: inherit;
  color: #111827;
  max-height: 120px;
  padding: 6px 0;

  &::placeholder { color: #9ca3af; }
  &:disabled { opacity: 0.55; }
}

.send-btn {
  width: 40px;
  height: 40px;
  border: none;
  border-radius: 10px;
  background: #e5e7eb;
  color: #9ca3af;
  display: flex;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  transition: all 0.2s;
  flex-shrink: 0;

  &.ready {
    background: linear-gradient(135deg, #0369A1 0%, #0EA5E9 100%);
    color: white;
    box-shadow: 0 3px 10px rgba(3, 105, 161, 0.3);

    &:hover { transform: scale(1.05); }
    &:active { transform: scale(0.97); }
  }

  &:disabled { cursor: not-allowed; }
}

.spin { animation: spin 1s linear infinite; }
@keyframes spin { from { transform: rotate(0deg); } to { transform: rotate(360deg); } }

/* Resume Preview Modal */
.preview-modal {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.45);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
  padding: 20px;
}

.preview-modal-content {
  background: white;
  border-radius: 14px;
  width: 100%;
  max-width: 560px;
  max-height: 75vh;
  overflow: hidden;
  box-shadow: 0 24px 48px rgba(0, 0, 0, 0.12);
}

.preview-modal-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
  background: #fafafa;
}

.preview-modal-header h3 {
  font-size: 15px;
  margin: 0;
  color: #1f2937;
}

.preview-modal-header .close-btn {
  width: 30px;
  height: 30px;
  border: none;
  border-radius: 8px;
  background: transparent;
  color: #9ca3af;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.2s;
}

.preview-modal-header .close-btn:hover {
  background: #f3f4f6;
  color: #374151;
}

.preview-modal-body {
  padding: 20px;
  overflow-y: auto;
  max-height: calc(75vh - 57px);
}

.resume-preview {
  line-height: 1.65;
}

.preview-section {
  margin-bottom: 20px;
}

.preview-section:last-child {
  margin-bottom: 0;
}

.preview-section h4 {
  font-size: 13px;
  font-weight: 600;
  color: #374151;
  margin: 0 0 10px;
  padding-bottom: 6px;
  border-bottom: 2px solid #0EA5E9;
  display: inline-block;
}

.preview-section.basic-info {
  text-align: center;
  padding-bottom: 16px;
  border-bottom: 1px solid #f0f0f0;
  margin-bottom: 20px;
}

.preview-section.basic-info h2 {
  font-size: 20px;
  font-weight: 700;
  color: #111827;
  margin: 0 0 4px;
}

.preview-section.basic-info .info-meta {
  font-size: 12px;
  color: #9ca3af;
}

.preview-section.basic-info .info-contact {
  margin-top: 8px;
  display: flex;
  justify-content: center;
  gap: 16px;
  font-size: 12px;
  color: #9ca3af;
}

.skills-list {
  display: flex;
  flex-wrap: wrap;
  gap: 6px;
}

.skill-tag {
  padding: 4px 10px;
  background: #e0f2fe;
  color: #0369A1;
  border-radius: 16px;
  font-size: 11.5px;
}

.timeline-item {
  margin-bottom: 14px;
}

.timeline-item:last-child {
  margin-bottom: 0;
}

.timeline-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 4px;
}

.timeline-title {
  font-size: 13px;
  font-weight: 600;
  color: #374151;
}

.timeline-time {
  font-size: 11px;
  color: #9ca3af;
  flex-shrink: 0;
  margin-left: 12px;
}

.timeline-item p {
  font-size: 13px;
  color: #4b5563;
  margin: 0;
  line-height: 1.6;
}
</style>

<style>
.ai-chat-page pre {
  background: #1e293b;
  color: #e2e8f0;
  padding: 12px 14px;
  border-radius: 8px;
  overflow-x: auto;
  font-size: 13px;
  margin: 8px 0;
}
.ai-chat-page code {
  font-family: 'Cascadia Code', Consolas, monospace;
}
.ai-chat-page strong { font-weight: 600; }
</style>
