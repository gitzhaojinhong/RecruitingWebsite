<template>
  <div class="detail-page">
    <div class="page-header">
      <button class="back-btn" @click="goBack">← 返回收件箱</button>
      <h2>投递记录详情</h2>
    </div>

    <div v-if="loading" class="loading-tip">加载中...</div>

    <div v-else-if="detail" class="detail-container">
      <div class="detail-section">
        <h4 class="section-title">求职者信息</h4>
        <div class="detail-grid">
          <div class="detail-item"><span class="label">姓名：</span><strong>{{ detail.seekerName }}</strong></div>
          <div class="detail-item"><span class="label">手机：</span>{{ detail.seekerPhone || '-' }}</div>
          <div class="detail-item"><span class="label">邮箱：</span>{{ detail.seekerEmail || '-' }}</div>
        </div>
      </div>

      <div class="detail-section">
        <h4 class="section-title">应聘岗位</h4>
        <div class="detail-grid">
          <div class="detail-item"><span class="label">岗位名称：</span><strong>{{ detail.job?.title }}</strong></div>
          <div class="detail-item"><span class="label">岗位标签：</span><span class="tag-badge">{{ detail.tag || '-' }}</span></div>
          <div class="detail-item"><span class="label">薪资范围：</span><strong class="salary-text">{{ formatSalary(detail.job?.salaryMin, detail.job?.salaryMax) }}</strong></div>
          <div class="detail-item"><span class="label">工作地点：</span>{{ detail.job?.location }}</div>
          <div class="detail-item"><span class="label">经验要求：</span>{{ detail.job?.experience || '-' }}</div>
          <div class="detail-item"><span class="label">学历要求：</span>{{ detail.job?.education || '-' }}</div>
          <div class="detail-item"><span class="label">招聘人数：</span>{{ detail.job?.headcount }}人</div>
        </div>
      </div>

      <div class="detail-section">
        <h4 class="section-title">简历信息</h4>
        <div v-if="detail.resume" class="resume-display">
          <div v-if="parsedResume" class="resume-body">

            <div class="resume-block" v-if="hasBasicInfo">
              <h5 class="block-title">基本信息</h5>
              <div class="info-grid">
                <div class="info-row"><span class="field-label">姓名</span><span class="field-value">{{ parsedResume.name || '-' }}</span></div>
                <div class="info-row"><span class="field-label">性别</span><span class="field-value">{{ parsedResume.gender || '-' }}</span></div>
                <div class="info-row"><span class="field-label">年龄</span><span class="field-value">{{ parsedResume.age ?? '-' }}</span></div>
                <div class="info-row"><span class="field-label">电话</span><span class="field-value">{{ parsedResume.phone || '-' }}</span></div>
                <div class="info-row full"><span class="field-label">邮箱</span><span class="field-value">{{ parsedResume.email || '-' }}</span></div>
              </div>
            </div>

            <div class="resume-block" v-if="parsedResume.education && parsedResume.education.school">
              <h5 class="block-title">教育经历</h5>
              <div class="sub-card">
                <div class="info-grid">
                  <div class="info-row"><span class="field-label">学校</span><span class="field-value">{{ parsedResume.education.school || '-' }}</span></div>
                  <div class="info-row"><span class="field-label">专业</span><span class="field-value">{{ parsedResume.education.major || '-' }}</span></div>
                  <div class="info-row"><span class="field-label">学历</span><span class="field-value">{{ parsedResume.education.degree || '-' }}</span></div>
                  <div class="info-row"><span class="field-label">时间</span><span class="field-value">{{ parsedResume.education.startDate || '' }} ~ {{ parsedResume.education.endDate || '至今' }}</span></div>
                </div>
              </div>
            </div>

            <div class="resume-block" v-if="parsedResume.workExperience && parsedResume.workExperience.length">
              <h5 class="block-title">工作经历</h5>
              <div v-for="(exp, idx) in parsedResume.workExperience" :key="'we-'+idx" class="sub-card">
                <div class="info-grid">
                  <div class="info-row"><span class="field-label">公司</span><span class="field-value strong">{{ exp.company || '-' }}</span></div>
                  <div class="info-row"><span class="field-label">职位</span><span class="field-value">{{ exp.position || '-' }}</span></div>
                  <div class="info-row"><span class="field-label">时间</span><span class="field-value">{{ exp.startDate || '' }} ~ {{ exp.endDate || '至今' }}</span></div>
                  <div class="info-row full"><span class="field-label">工作内容</span><span class="field-value">{{ exp.description || '-' }}</span></div>
                </div>
              </div>
            </div>

            <div class="resume-block" v-if="parsedResume.projectExperience && parsedResume.projectExperience.length">
              <h5 class="block-title">项目经历</h5>
              <div v-for="(proj, idx) in parsedResume.projectExperience" :key="'pe-'+idx" class="sub-card">
                <div class="info-grid">
                  <div class="info-row"><span class="field-label">项目名称</span><span class="field-value strong">{{ proj.name || '-' }}</span></div>
                  <div class="info-row"><span class="field-label">担任角色</span><span class="field-value">{{ proj.role || '-' }}</span></div>
                  <div class="info-row"><span class="field-label">时间</span><span class="field-value">{{ proj.startDate || '' }} ~ {{ proj.endDate || '至今' }}</span></div>
                  <div class="info-row full"><span class="field-label">项目描述</span><span class="field-value">{{ proj.description || '-' }}</span></div>
                </div>
              </div>
            </div>

            <div class="resume-block" v-if="parsedResume.skills && parsedResume.skills.length">
              <h5 class="block-title">专业技能</h5>
              <div class="tag-list">
                <span v-for="(s, idx) in parsedResume.skills" :key="'skill-'+idx" class="skill-tag">{{ s }}</span>
              </div>
            </div>

            <div class="resume-block" v-if="parsedResume.selfEvaluation">
              <h5 class="block-title">自我评价</h5>
              <p class="eval-text">{{ parsedResume.selfEvaluation }}</p>
            </div>

          </div>
          <p v-else class="empty-resume">暂无简历信息</p>
        </div>
        <p v-else class="empty-resume">暂无简历信息</p>
      </div>

      <div class="action-bar">
        <button
          class="interview-btn"
          @click="openInterviewModal"
        >发起面试</button>
      </div>
    </div>

    <!-- 发起面试弹窗 -->
    <div class="modal-overlay" v-if="showInterviewModal" @click.self="closeInterviewModal">
      <div class="modal-content">
        <h3>安排面试</h3>
        <div class="form-grid">
          <div class="form-group full-width">
            <label>面试时间 <span class="required">*</span></label>
            <input v-model="interviewForm.interviewTime" type="datetime-local" />
          </div>
          <div class="form-group full-width">
            <label>面试地点 <span class="required">*</span></label>
            <input v-model="interviewForm.interviewLocation" type="text" placeholder="如：北京市朝阳区XX大厦A座301会议室" />
          </div>
          <div class="form-group">
            <label>联系人 <span class="required">*</span></label>
            <input v-model="interviewForm.contactPerson" type="text" placeholder="面试官姓名" />
          </div>
          <div class="form-group">
            <label>联系电话 <span class="required">*</span></label>
            <input v-model="interviewForm.contactPhone" type="text" placeholder="面试官电话" />
          </div>
        </div>
        <div class="modal-actions">
          <button class="cancel-btn" @click="closeInterviewModal">取 消</button>
          <button class="submit-btn" @click="handleSubmitInterview" :disabled="submitting">{{ submitting ? '提交中...' : '确认安排' }}</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import {
  getHrApplicationDetail,
  updateApplicationStatus,
  createInterview,
  type HrApplicationDetail
} from '../api/hrApplication'
import { showMessage } from '../utils/message'

const route = useRoute()
const router = useRouter()
const loading = ref(true)
const detail = ref<HrApplicationDetail | null>(null)

const showInterviewModal = ref(false)
const submitting = ref(false)

const interviewForm = reactive({
  interviewTime: '',
  interviewLocation: '',
  contactPerson: '',
  contactPhone: ''
})

function formatSalary(min: number | undefined, max: number | undefined) {
  if (!min && !max) return '-'
  const k1 = Math.round((min || 0) / 1000)
  const k2 = Math.round((max || 0) / 1000)
  return `${k1}K-${k2}K`
}

function formatDateTime(str: string | undefined) {
  if (!str) return '-'
  return str.replace('T', ' ').substring(0, 16)
}

const parsedResume = computed(() => {
  if (!detail.value?.resume?.content) return null
  try {
    return JSON.parse(detail.value.resume.content)
  } catch {
    return null
  }
})

const hasBasicInfo = computed(() => {
  if (!parsedResume.value) return false
  const r = parsedResume.value
  return !!(r.name || r.gender || r.age || r.phone || r.email)
})

async function fetchDetail() {
  const applicationId = Number(route.params.id)
  loading.value = true
  try {
    await updateApplicationStatus(applicationId, 2)
    const res = await getHrApplicationDetail(applicationId)
    if (res.code === 200) {
      detail.value = res.data
    }
  } finally {
    loading.value = false
  }
}

function goBack() {
  router.push({ name: 'HrApplications' })
}

function openInterviewModal() {
  interviewForm.interviewTime = ''
  interviewForm.interviewLocation = ''
  interviewForm.contactPerson = ''
  interviewForm.contactPhone = ''
  showInterviewModal.value = true
}

function closeInterviewModal() {
  showInterviewModal.value = false
}

async function handleSubmitInterview() {
  if (!interviewForm.interviewTime) {
    showMessage('请选择面试时间', 'warning')
    return
  }
  if (!interviewForm.interviewLocation.trim()) {
    showMessage('请输入面试地点', 'warning')
    return
  }
  if (!interviewForm.contactPerson.trim()) {
    showMessage('请输入联系人', 'warning')
    return
  }
  if (!interviewForm.contactPhone.trim()) {
    showMessage('请输入联系电话', 'warning')
    return
  }
  submitting.value = true
  try {
    const applicationId = Number(route.params.id)
    const res = await createInterview({
      applicationId,
      interviewTime: interviewForm.interviewTime,
      interviewLocation: interviewForm.interviewLocation.trim(),
      contactPerson: interviewForm.contactPerson.trim(),
      contactPhone: interviewForm.contactPhone.trim()
    })
    if (res.code === 200) {
      showMessage('面试安排成功', 'success')
      closeInterviewModal()
    }
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchDetail()
})
</script>

<style scoped>
.detail-page {
  max-width: 900px;
  margin: 0 auto;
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

.loading-tip {
  text-align: center;
  padding: 60px 0;
  color: #aaa;
  font-size: 15px;
}

.detail-container {
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  padding: 28px 30px;
}

.detail-section {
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

.detail-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px;
}

.detail-item {
  font-size: 14px;
  color: #555;
}
.detail-item .label {
  color: #999;
  font-size: 13px;
}
.salary-text {
  color: #ff6b35;
  font-size: 15px;
}

.tag-badge {
  display: inline-block;
  padding: 2px 10px;
  background: #f0efff;
  color: #667eea;
  border-radius: 4px;
  font-size: 12px;
}

.resume-display {
  background: #fafbfc;
  border-radius: 8px;
  padding: 20px 24px;
}

.resume-body {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.resume-block {
  background: #fff;
  border-radius: 8px;
  padding: 18px 20px;
  border: 1px solid #eef0f4;
}

.block-title {
  font-size: 15px;
  font-weight: 600;
  color: #333;
  margin-bottom: 14px;
  padding-bottom: 8px;
  border-bottom: 2px solid #667eea;
  display: inline-block;
}

.resume-body .info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px 24px;
}

.info-row {
  display: flex;
  align-items: baseline;
  gap: 8px;
  font-size: 13px;
}
.info-row.full {
  grid-column: 1 / -1;
}

.field-label {
  color: #999;
  white-space: nowrap;
  min-width: 56px;
}

.field-value {
  color: #444;
  word-break: break-all;
}
.field-value.strong {
  font-weight: 600;
  color: #333;
}

.sub-card {
  background: #fafbfc;
  border-radius: 6px;
  padding: 14px 16px;
  margin-bottom: 10px;
  border-left: 3px solid #667eea;
}
.sub-card:last-child { margin-bottom: 0; }

.tag-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.skill-tag {
  padding: 3px 12px;
  background: linear-gradient(135deg, #f0efff, #e8ecff);
  color: #667eea;
  border-radius: 14px;
  font-size: 13px;
  font-weight: 500;
}

.eval-text {
  font-size: 14px;
  line-height: 1.8;
  color: #555;
  margin: 0;
}

.empty-resume {
  color: #aaa;
  text-align: center;
  padding: 20px 0;
}

.action-bar {
  display: flex;
  justify-content: flex-end;
  padding-top: 20px;
  border-top: 1px solid #f0f0f0;
  margin-top: 10px;
}

.interview-btn {
  padding: 10px 28px;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  background: linear-gradient(135deg, #52c41a 0%, #389e0d 100%);
  color: #fff;
}
.interview-btn:hover { opacity: 0.9; }

.modal-overlay {
  position: fixed;
  top: 0; left: 0; right: 0; bottom: 0;
  background: rgba(0, 0, 0, 0.45);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.modal-content {
  background: #fff;
  border-radius: 10px;
  padding: 28px 30px;
  width: 520px;
}

.modal-content h3 {
  font-size: 18px;
  margin-bottom: 20px;
  color: #333;
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 5px;
}
.form-group.full-width {
  grid-column: 1 / -1;
}

.form-group label {
  font-size: 13px;
  color: #666;
  font-weight: 500;
}
.required { color: #ff4d4f; }

.form-group input {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  box-sizing: border-box;
  font-family: inherit;
}
.form-group input:focus { border-color: #667eea; }

.modal-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 20px;
  padding-top: 16px;
  border-top: 1px solid #f0f0f0;
}

.cancel-btn, .submit-btn {
  padding: 8px 22px;
  border: none;
  border-radius: 6px;
  font-size: 13px;
  cursor: pointer;
}
.cancel-btn { background: #f0f0f0; color: #555; }
.submit-btn { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: #fff; }
.submit-btn:disabled { opacity: 0.6; }
</style>
