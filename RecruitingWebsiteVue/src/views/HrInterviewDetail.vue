<template>
  <div class="hr-interview-detail">
    <div class="page-header">
      <h2>面试详情</h2>
      <button class="back-btn" @click="goBack">← 返回列表</button>
    </div>

    <div v-if="loading" class="loading-tip">加载中...</div>

    <div v-else-if="detail" class="detail-content">
      <div class="info-section">
        <h3>岗位信息</h3>
        <div class="info-grid">
          <div class="info-item">
            <span class="label">岗位名称</span>
            <span class="value">{{ detail.job?.title }}</span>
          </div>
          <div class="info-item">
            <span class="label">薪资范围</span>
            <span class="value">{{ formatSalary(detail.job?.salaryMin, detail.job?.salaryMax) }}</span>
          </div>
          <div class="info-item">
            <span class="label">工作地点</span>
            <span class="value">{{ detail.job?.location }}</span>
          </div>
          <div class="info-item">
            <span class="label">经验要求</span>
            <span class="value">{{ detail.job?.experience || '不限' }}</span>
          </div>
          <div class="info-item">
            <span class="label">学历要求</span>
            <span class="value">{{ detail.job?.education || '不限' }}</span>
          </div>
          <div class="info-item">
            <span class="label">招聘人数</span>
            <span class="value">{{ detail.job?.headcount }}人</span>
          </div>
          <div class="info-item">
            <span class="label">岗位标签</span>
            <span class="value tag-value">{{ detail.tag || '-' }}</span>
          </div>
        </div>
      </div>

      <div class="info-section">
        <h3>求职者信息</h3>
        <div class="info-grid">
          <div class="info-item">
            <span class="label">姓名</span>
            <span class="value">{{ detail.seekerName }}</span>
          </div>
          <div class="info-item">
            <span class="label">手机号</span>
            <span class="value">{{ detail.seekerPhone }}</span>
          </div>
          <div class="info-item">
            <span class="label">邮箱</span>
            <span class="value">{{ detail.seekerEmail || '-' }}</span>
          </div>
        </div>
      </div>

      <div class="info-section" v-if="detail.comment">
        <h3>面试评价</h3>
        <div class="comment-box">{{ detail.comment }}</div>
      </div>

      <div class="info-section" v-if="detail.resume">
        <h3>简历信息</h3>
        <div class="resume-display">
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
        </div>
      </div>

      <!-- 面试安排 - 放在最下方 -->
      <div class="info-section interview-section">
        <div class="section-header-row">
          <h3>面试安排</h3>
          <button class="edit-toggle-btn" @click="toggleEditInfo" v-if="canEditInfo">
            {{ editingInfo ? '取消编辑' : '✎ 修改安排' }}
          </button>
        </div>

        <!-- 展示模式 -->
        <template v-if="!editingInfo">
          <div class="info-grid">
            <div class="info-item full-width">
              <span class="label">面试时间</span>
              <span class="value highlight">{{ formatDateTime(detail.interviewTime) }}</span>
            </div>
            <div class="info-item full-width">
              <span class="label">面试地点</span>
              <span class="value">{{ detail.interviewLocation }}</span>
            </div>
            <div class="info-item">
              <span class="label">联系人</span>
              <span class="value">{{ detail.contactPerson }}</span>
            </div>
            <div class="info-item">
              <span class="label">联系电话</span>
              <span class="value">{{ detail.contactPhone }}</span>
            </div>
            <div class="info-item full-width">
              <span class="label">当前状态</span>
              <span :class="['status-badge', statusClass(detail.status)]">{{ detail.statusText || statusText(detail.status) }}</span>
            </div>
          </div>
        </template>

        <!-- 编辑模式 -->
        <template v-if="editingInfo">
          <div class="edit-form-inline">
            <div class="form-grid">
              <div class="form-group">
                <label>面试时间</label>
                <input v-model="editForm.interviewTime" type="datetime-local" />
              </div>
              <div class="form-group">
                <label>面试地点</label>
                <input v-model="editForm.interviewLocation" type="text" placeholder="请输入面试地点" />
              </div>
              <div class="form-group">
                <label>联系人</label>
                <input v-model="editForm.contactPerson" type="text" placeholder="请输入联系人" />
              </div>
              <div class="form-group">
                <label>联系电话</label>
                <input v-model="editForm.contactPhone" type="text" placeholder="请输入联系电话" />
              </div>
            </div>
            <div class="inline-actions">
              <button class="save-btn" @click="handleUpdateInfo" :disabled="submittingInfo">
                {{ submittingInfo ? '保存中...' : '保存修改' }}
              </button>
            </div>
          </div>
        </template>

        <!-- 面试结果操作 -->
        <div class="result-area" v-if="canEditResult">
          <div class="result-divider"></div>
          <h4 class="result-subtitle">填写面试结果</h4>
          <div class="result-form-inline">
            <div class="form-group">
              <label>面试结果</label>
              <select v-model="resultForm.status">
                <option value="">请选择</option>
                <option value="3">面试通过（录用）</option>
                <option value="4">面试淘汰</option>
              </select>
            </div>
            <div class="form-group flex-grow">
              <label>面试评价</label>
              <textarea v-model="resultForm.comment" rows="2" placeholder="请输入面试评价..."></textarea>
            </div>
            <button class="submit-result-btn" @click="handleUpdateResult" :disabled="submittingResult">
              {{ submittingResult ? '提交中...' : '提交结果' }}
            </button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getHrInterviewDetail, updateHrInterviewInfo, updateHrInterviewResult, type HrInterviewDetail } from '../api/hrInterview'

const route = useRoute()
const router = useRouter()

const loading = ref(true)
const submittingInfo = ref(false)
const submittingResult = ref(false)
const editingInfo = ref(false)
const detail = ref<HrInterviewDetail | null>(null)

const editForm = ref({
  interviewTime: '',
  interviewLocation: '',
  contactPerson: '',
  contactPhone: ''
})

const resultForm = ref({
  status: '' as string,
  comment: ''
})

onMounted(() => {
  fetchDetail()
})

async function fetchDetail() {
  loading.value = true
  try {
    const id = route.params.id as string
    const res = await getHrInterviewDetail(Number(id))
    if (res.code === 200 && res.data) {
      detail.value = res.data

      editForm.value = {
        interviewTime: formatDateTimeLocal(res.data.interviewTime),
        interviewLocation: res.data.interviewLocation || '',
        contactPerson: res.data.contactPerson || '',
        contactPhone: res.data.contactPhone || ''
      }
    }
  } catch (e) {
    console.error('获取面试详情失败', e)
  } finally {
    loading.value = false
  }
}

function goBack() {
  router.push('/hr/interviews')
}

const canEditInfo = computed(() => true)

const canEditResult = computed(() => {
  const s = detail.value?.status
  return s !== 3 && s !== 4
})

function toggleEditInfo() {
  if (editingInfo.value) {
    editingInfo.value = false
    return
  }
  editForm.value = {
    interviewTime: formatDateTimeLocal(detail.value?.interviewTime || ''),
    interviewLocation: detail.value?.interviewLocation || '',
    contactPerson: detail.value?.contactPerson || '',
    contactPhone: detail.value?.contactPhone || ''
  }
  editingInfo.value = true
}

async function handleUpdateInfo() {
  if (!editForm.value.interviewTime || !editForm.value.interviewLocation) {
    alert('请填写完整面试时间和地点')
    return
  }

  submittingInfo.value = true
  try {
    const id = route.params.id as string
    await updateHrInterviewInfo(Number(id), {
      interviewTime: new Date(editForm.value.interviewTime).toISOString(),
      interviewLocation: editForm.value.interviewLocation,
      contactPerson: editForm.value.contactPerson,
      contactPhone: editForm.value.contactPhone
    })
    alert('修改成功')
    editingInfo.value = false
    fetchDetail()
  } catch (e: any) {
    alert(e.response?.data?.msg || '修改失败')
  } finally {
    submittingInfo.value = false
  }
}

async function handleUpdateResult() {
  if (!resultForm.value.status) {
    alert('请选择面试结果')
    return
  }

  submittingResult.value = true
  try {
    const id = route.params.id as string
    await updateHrInterviewResult(Number(id), {
      status: Number(resultForm.value.status),
      comment: resultForm.value.comment
    })
    alert('操作成功')
    fetchDetail()
  } catch (e: any) {
    alert(e.response?.data?.msg || '操作失败')
  } finally {
    submittingResult.value = false
  }
}

function formatSalary(min?: number, max?: number): string {
  if (min == null || max == null) return '-'
  return `${min / 1000}K - ${max / 1000}K`
}

function formatDate(dateStr: string): string {
  if (!dateStr) return '-'
  const d = new Date(dateStr)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
}

function formatDateTime(dateStr: string): string {
  if (!dateStr) return '-'
  const d = new Date(dateStr)
  const y = d.getFullYear()
  const m = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const h = String(d.getHours()).padStart(2, '0')
  const min = String(d.getMinutes()).padStart(2, '0')
  return `${y}-${m}-${day} ${h}:${min}`
}

function formatDateTimeLocal(dateStr: string): string {
  if (!dateStr) return ''
  const d = new Date(dateStr)
  return d.toISOString().slice(0, 16)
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
</script>

<style scoped>
.hr-interview-detail {
  max-width: 1000px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.page-header h2 {
  font-size: 22px;
  color: #333;
  font-weight: 600;
}

.back-btn {
  padding: 8px 18px;
  border: 1px solid #ddd;
  border-radius: 6px;
  background: #fff;
  color: #666;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.2s;
}

.back-btn:hover {
  background: #f5f5f5;
  border-color: #bbb;
}

.loading-tip {
  text-align: center;
  padding: 60px;
  color: #999;
}

.detail-content {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.info-section {
  background: #fff;
  border-radius: 10px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.info-section h3 {
  font-size: 16px;
  color: #333;
  margin-bottom: 18px;
  padding-bottom: 12px;
  border-bottom: 2px solid #667eea;
  display: inline-block;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
}

.info-item {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.info-item.full-width {
  grid-column: 1 / -1;
}

.info-item .label {
  font-size: 13px;
  color: #888;
}

.info-item .value {
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.info-item .value.highlight {
  color: #667eea;
  font-weight: 600;
  font-size: 15px;
}

.tag-value {
  background: #e8f0fe;
  color: #1967d2;
  padding: 2px 10px;
  border-radius: 4px;
  display: inline-block;
  width: fit-content;
}

.status-badge {
  display: inline-block;
  padding: 4px 14px;
  border-radius: 14px;
  font-size: 13px;
  font-weight: 500;
}

.status-wait {
  background: #fff7e6;
  color: #fa8c16;
}

.status-confirm {
  background: #e6f7ff;
  color: #1890ff;
}

.status-abandon {
  background: #f5f5f5;
  color: #999;
}

.status-pass {
  background: #f6ffed;
  color: #52c41a;
}

.status-fail {
  background: #fff2f0;
  color: #ff4d4f;
}

.comment-box {
  background: #fafafa;
  padding: 16px 20px;
  border-radius: 8px;
  font-size: 14px;
  line-height: 1.8;
  color: #555;
  border-left: 3px solid #667eea;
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

.info-grid {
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

.interview-section {
  border: 2px solid #667eea;
}

.section-header-row {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 18px;
  padding-bottom: 12px;
  border-bottom: 2px solid #667eea;
}
.section-header-row h3 {
  margin: 0;
  padding: 0;
  border: none;
  display: inline-block;
}

.edit-toggle-btn {
  padding: 6px 16px;
  border: 1px solid #667eea;
  border-radius: 6px;
  background: transparent;
  color: #667eea;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.3s;
  white-space: nowrap;
}
.edit-toggle-btn:hover {
  background: #667eea;
  color: #fff;
}

.edit-form-inline {
  background: #f8faff;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #e8ecff;
}

.inline-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 14px;
  padding-top: 14px;
  border-top: 1px solid #eef0f4;
}

.result-area {
  margin-top: 24px;
}

.result-divider {
  height: 1px;
  background: linear-gradient(to right, transparent, #e0e0e0, transparent);
  margin-bottom: 20px;
}

.result-subtitle {
  font-size: 15px;
  color: #333;
  font-weight: 600;
  margin-bottom: 14px;
}

.result-form-inline {
  display: flex;
  align-items: flex-end;
  gap: 12px;
  background: #fafafa;
  border-radius: 8px;
  padding: 16px 18px;
  border: 1px solid #eee;
}
.result-form-inline .form-group {
  min-width: 0;
  margin: 0;
}
.result-form-inline .form-group.flex-grow {
  flex: 1;
  min-width: 180px;
}
.result-form-inline .form-group label {
  font-size: 12px;
  margin-bottom: 4px;
}
.result-form-inline .form-group select,
.result-form-inline .form-group textarea {
  padding: 8px 12px;
  font-size: 13px;
}
.result-form-inline textarea {
  resize: vertical;
  min-height: 40px;
}
.result-form-inline .submit-result-btn {
  flex-shrink: 0;
  align-self: center;
  white-space: nowrap;
}

.form-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-group.full-width {
  grid-column: 1 / -1;
}

.form-group label {
  font-size: 13px;
  color: #666;
  font-weight: 500;
}

.form-group input,
.form-group select,
.form-group textarea {
  padding: 10px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.3s;
}

.form-group input:focus,
.form-group select:focus,
.form-group textarea:focus {
  border-color: #667eea;
}

.form-group textarea {
  resize: vertical;
  min-height: 80px;
}

.save-btn,
.submit-result-btn {
  padding: 10px 28px;
  border: none;
  border-radius: 6px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.save-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
}

.save-btn:hover:not(:disabled) {
  opacity: 0.9;
}

.submit-result-btn {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  color: #fff;
  font-weight: 600;
}

.submit-result-btn:hover:not(:disabled) {
  opacity: 0.9;
}

.save-btn:disabled,
.submit-result-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}
</style>
