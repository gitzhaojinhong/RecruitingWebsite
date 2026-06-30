<template>
  <div class="job-detail-page">
    <div class="page-header">
      <button class="back-btn" @click="$router.push('/hr/jobs')">← 返回列表</button>
      <h2>岗位详情</h2>
      <div class="header-actions">
        <button class="delete-btn" @click="handleDelete">删 除</button>
        <button v-if="!editing" class="edit-btn" @click="startEdit">编 辑</button>
      </div>
    </div>

    <div class="detail-body" v-if="detail">
      <div class="info-section">
        <h3 class="section-title">基本信息</h3>

        <template v-if="!editing">
          <div class="info-grid">
            <div class="info-item"><span class="label">岗位名称</span><span class="value strong">{{ detail.title }}</span></div>
            <div class="info-item"><span class="label">岗位标签</span><span class="value"><span class="tag-badge">{{ detail.tag || '-' }}</span></span></div>
            <div class="info-item"><span class="label">薪资范围</span><span class="value salary">{{ formatSalary(detail.salaryMin, detail.salaryMax) }}</span></div>
            <div class="info-item"><span class="label">工作地点</span><span class="value">{{ detail.location }}</span></div>
            <div class="info-item"><span class="label">经验要求</span><span class="value">{{ detail.experience || '不限' }}</span></div>
            <div class="info-item"><span class="label">学历要求</span><span class="value">{{ detail.education || '不限' }}</span></div>
            <div class="info-item"><span class="label">招聘人数</span><span class="value">{{ detail.headcount }}人</span></div>
          </div>
        </template>

        <template v-else>
          <div class="edit-form-area">
            <div class="form-grid">
              <div class="form-group full-width">
                <label>岗位标题 <span class="required">*</span></label>
                <input v-model="form.title" type="text" placeholder="如：Java高级开发工程师" />
              </div>
              <div class="form-group">
                <label>岗位标签 <span class="required">*</span></label>
                <select v-model="form.tagId">
                  <option value="">请选择</option>
                  <option v-for="t in tagList" :key="t.id" :value="t.id">{{ t.tagName }}</option>
                </select>
              </div>
              <div class="form-group">
                <label>最低薪资 (元/月) <span class="required">*</span></label>
                <input v-model.number="form.salaryMin" type="number" placeholder="25000" min="0" />
              </div>
              <div class="form-group">
                <label>最高薪资 (元/月) <span class="required">*</span></label>
                <input v-model.number="form.salaryMax" type="number" placeholder="40000" min="0" />
              </div>
              <div class="form-group">
                <label>工作地点 <span class="required">*</span></label>
                <input v-model="form.location" type="text" placeholder="北京市朝阳区" />
              </div>
              <div class="form-group">
                <label>经验要求</label>
                <select v-model="form.experience">
                  <option value="">不限</option>
                  <option value="无经验">无经验</option>
                  <option value="1~3年">1~3年</option>
                  <option value="3~5年">3~5年</option>
                  <option value="5年以上">5年以上</option>
                </select>
              </div>
              <div class="form-group">
                <label>学历要求</label>
                <select v-model="form.education">
                  <option value="">不限</option>
                  <option value="专科">专科</option>
                  <option value="本科">本科</option>
                  <option value="研究生硕士">硕士研究生</option>
                  <option value="研究生博士">博士研究生</option>
                </select>
              </div>
              <div class="form-group">
                <label>招聘人数 <span class="required">*</span></label>
                <input v-model.number="form.headcount" type="number" placeholder="3" min="1" />
              </div>
              <div class="form-group full-width">
                <label>职位描述</label>
                <textarea v-model="form.description" rows="4" placeholder="岗位职责描述..."></textarea>
              </div>
              <div class="form-group full-width">
                <label>任职要求</label>
                <textarea v-model="form.requirements" rows="4" placeholder="技能要求、资格条件等..."></textarea>
              </div>
            </div>
            <div class="inline-actions">
              <button class="cancel-btn" @click="editing = false">取 消</button>
              <button class="save-btn" @click="handleSave" :disabled="submitting">{{ submitting ? '保存中...' : '保存修改' }}</button>
            </div>
          </div>
        </template>
      </div>

      <div class="info-section" v-if="!editing">
        <h3 class="section-title">职位描述</h3>
        <p class="desc-text">{{ detail.description || '-' }}</p>
      </div>

      <div class="info-section" v-if="!editing">
        <h3 class="section-title">任职要求</h3>
        <p class="desc-text">{{ detail.requirements || '-' }}</p>
      </div>

      <div class="info-section time-section" v-if="!editing">
        <h3 class="section-title">时间信息</h3>
        <div class="time-row">
          <span class="time-item"><span class="label">创建时间：</span>{{ formatDateTime(detail.createdAt) }}</span>
          <span class="time-item"><span class="label">更新时间：</span>{{ formatDateTime(detail.updatedAt) }}</span>
        </div>
      </div>
    </div>

    <div class="no-data" v-else-if="!loading">
      <p>未找到岗位信息</p>
      <button class="back-link" @click="$router.push('/hr/jobs')">← 返回列表</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getHrJobDetail, updateHrJob, deleteHrJob, getJobTagList, type HrJobItem, type CreateJobData } from '../api/hrJob'
import { showMessage } from '../utils/message'

const route = useRoute()
const router = useRouter()

const loading = ref(true)
const editing = ref(false)
const submitting = ref(false)
const detail = ref<HrJobItem | null>(null)
const tagList = ref<{ id: number; tagName: string }[]>([])

const form = reactive<CreateJobData>({
  tagId: 0,
  title: '',
  salaryMin: 0,
  salaryMax: 0,
  location: '',
  experience: '',
  education: '',
  headcount: 1,
  description: '',
  requirements: ''
})

function formatSalary(min: number, max: number) {
  const k1 = Math.round(min / 1000)
  const k2 = Math.round(max / 1000)
  return `${k1}K-${k2}K`
}

function formatDateTime(str: string | undefined) {
  if (!str) return '-'
  return str.replace('T', ' ').substring(0, 16)
}

async function fetchTags() {
  try {
    const res = await getJobTagList()
    if (res.code === 200) {
      tagList.value = res.data || []
    }
  } catch {}
}

async function fetchDetail() {
  loading.value = true
  try {
    const id = Number(route.params.id)
    const res = await getHrJobDetail(id)
    if (res.code === 200) {
      detail.value = res.data
    }
  } finally {
    loading.value = false
  }
}

function startEdit() {
  if (!detail.value) return
  form.tagId = detail.value.tagId || 0
  form.title = detail.value.title || ''
  form.salaryMin = detail.value.salaryMin || 0
  form.salaryMax = detail.value.salaryMax || 0
  form.location = detail.value.location || ''
  form.experience = detail.value.experience || ''
  form.education = detail.value.education || ''
  form.headcount = detail.value.headcount || 1
  form.description = detail.value.description || ''
  form.requirements = detail.value.requirements || ''
  editing.value = true
}

async function handleSave() {
  if (!form.title.trim()) { showMessage('请输入岗位标题', 'warning'); return }
  if (!form.salaryMin || !form.salaryMax) { showMessage('请输入薪资范围', 'warning'); return }
  if (!form.location.trim()) { showMessage('请输入工作地点', 'warning'); return }
  if (!form.headcount || form.headcount < 1) { showMessage('请输入正确的招聘人数', 'warning'); return }

  submitting.value = true
  try {
    const res = await updateHrJob(detail.value!.id, form)
    if (res.code === 200) {
      showMessage('修改成功', 'success')
      editing.value = false
      fetchDetail()
    }
  } finally {
    submitting.value = false
  }
}

async function handleDelete() {
  if (!confirm('确定要删除该岗位吗？')) return
  try {
    const res = await deleteHrJob(Number(route.params.id))
    if (res.code === 200) {
      showMessage('删除成功', 'success')
      router.push('/hr/jobs')
    }
  } catch {}
}

onMounted(() => {
  fetchTags()
  fetchDetail()
})
</script>

<style scoped>
.job-detail-page {
  max-width: 900px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 24px;
}
.page-header h2 {
  font-size: 20px;
  color: #333;
  flex: 1;
}

.back-btn {
  padding: 6px 16px;
  border: 1px solid #ddd;
  border-radius: 6px;
  background: #fff;
  font-size: 13px;
  cursor: pointer;
  color: #555;
  transition: all 0.3s;
}
.back-btn:hover { border-color: #667eea; color: #667eea; }

.header-actions {
  display: flex;
  gap: 10px;
}

.edit-btn {
  padding: 7px 20px;
  border: 1px solid #667eea;
  border-radius: 6px;
  background: transparent;
  color: #667eea;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.3s;
}
.edit-btn:hover { background: #667eea; color: #fff; }

.delete-btn {
  padding: 7px 20px;
  border: 1px solid #ff4d4f;
  border-radius: 6px;
  background: transparent;
  color: #ff4d4f;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.3s;
}
.delete-btn:hover { background: #ff4d4f; color: #fff; }

.detail-body {
  display: flex;
  flex-direction: column;
  gap: 18px;
}

.info-section {
  background: #fff;
  border-radius: 8px;
  padding: 24px 28px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.section-title {
  font-size: 16px;
  font-weight: 600;
  color: #333;
  margin-bottom: 18px;
  padding-bottom: 12px;
  border-bottom: 2px solid #f0efff;
}

.info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 14px 24px;
}

.info-item {
  display: flex;
  align-items: baseline;
  gap: 8px;
  font-size: 14px;
}
.info-item .label {
  color: #999;
  white-space: nowrap;
  font-size: 13px;
}
.info-item .value {
  color: #444;
}
.info-item .value.strong {
  font-weight: 600;
  font-size: 15px;
  color: #333;
}
.info-item .value.salary {
  font-weight: 700;
  color: #ff6b35;
  font-size: 16px;
}

.tag-badge {
  display: inline-block;
  padding: 2px 10px;
  background: #f0efff;
  color: #667eea;
  border-radius: 4px;
  font-size: 12px;
}

.desc-text {
  font-size: 14px;
  line-height: 1.8;
  color: #555;
  white-space: pre-wrap;
}

.time-section .time-row {
  display: flex;
  gap: 32px;
}
.time-item {
  font-size: 13px;
  color: #888;
}
.time-item .label {
  color: #999;
}

.edit-form-area {
  background: #fafbff;
  border-radius: 8px;
  padding: 20px;
  border: 1px solid #eef0f4;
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

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 9px 12px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  box-sizing: border-box;
  font-family: inherit;
  transition: border-color 0.3s;
}
.form-group input:focus,
.form-group select:focus,
.form-group textarea:focus { border-color: #667eea; }
.form-group textarea { resize: vertical; }

.inline-actions {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 16px;
  padding-top: 16px;
  border-top: 1px solid #eef0f4;
}

.cancel-btn {
  padding: 8px 22px;
  border: none;
  border-radius: 6px;
  background: #f0f0f0;
  color: #555;
  font-size: 13px;
  cursor: pointer;
}

.save-btn {
  padding: 8px 22px;
  border: none;
  border-radius: 6px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  font-size: 13px;
  cursor: pointer;
}
.save-btn:disabled { opacity: 0.6; cursor: not-allowed; }

.no-data {
  text-align: center;
  padding: 80px 20px;
  color: #aaa;
  font-size: 15px;
}
.no-data p { margin-bottom: 16px; }

.back-link {
  padding: 8px 22px;
  border: 1px solid #667eea;
  border-radius: 6px;
  background: transparent;
  color: #667eea;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}
.back-link:hover { background: #667eea; color: #fff; }
</style>
