<template>
  <div class="resume-edit-page">
    <div class="page-header">
      <button class="back-btn" @click="$router.push('/home/profile/resume')">← 返回列表</button>
      <h2>{{ isNew ? '新建简历' : '简历详情' }}</h2>
      <div class="header-actions" v-if="!isNew && !editing">
        <button class="delete-btn" @click="handleDelete">删 除</button>
        <button class="edit-btn" @click="startEdit">编 辑</button>
      </div>
    </div>

    <div class="form-body" v-if="isNew || loaded">
      <div v-if="editing || isNew" class="form-scroll-area">

        <div class="form-section">
          <h4 class="section-title">简历标题</h4>
          <div class="form-grid two-col">
            <div class="form-item full">
              <input v-model="f.title" type="text" placeholder="请输入简历标题，如：Java开发工程师简历" />
            </div>
          </div>
        </div>

        <div class="form-section">
          <h4 class="section-title"><span class="num">1</span> 基本信息</h4>
          <div class="form-grid two-col">
            <div class="form-item">
              <label>姓名</label>
              <input v-model="f.name" type="text" placeholder="请输入姓名" />
            </div>
            <div class="form-item">
              <label>性别</label>
              <select v-model="f.gender">
                <option value="">请选择</option>
                <option value="男">男</option>
                <option value="女">女</option>
              </select>
            </div>
            <div class="form-item">
              <label>年龄</label>
              <input v-model.number="f.age" type="number" min="0" max="120" placeholder="如：25" />
            </div>
            <div class="form-item">
              <label>电话</label>
              <input v-model="f.phone" type="text" placeholder="请输入手机号" />
            </div>
            <div class="form-item full">
              <label>邮箱</label>
              <input v-model="f.email" type="email" placeholder="请输入邮箱" />
            </div>
          </div>
        </div>

        <div class="form-section">
          <h4 class="section-title"><span class="num">2</span> 教育经历</h4>
          <div class="single-block">
            <div class="form-grid two-col">
              <div class="form-item full">
                <label>学校名称</label>
                <input v-model="f.education.school" type="text" placeholder="请输入学校名称" />
              </div>
              <div class="form-item">
                <label>专业</label>
                <input v-model="f.education.major" type="text" placeholder="请输入专业" />
              </div>
              <div class="form-item">
                <label>学历</label>
                <select v-model="f.education.degree">
                  <option value="">请选择</option>
                  <option value="高中">高中</option>
                  <option value="大专">大专</option>
                  <option value="本科">本科</option>
                  <option value="硕士">硕士</option>
                  <option value="博士">博士</option>
                </select>
              </div>
              <div class="form-item">
                <label>开始时间</label>
                <input v-model="f.education.startDate" type="month" />
              </div>
              <div class="form-item">
                <label>结束时间</label>
                <input v-model="f.education.endDate" type="month" />
              </div>
            </div>
          </div>
        </div>

        <div class="form-section">
          <h4 class="section-title"><span class="num">3</span> 工作经历</h4>
          <div class="dynamic-list">
            <div v-for="(exp, idx) in f.workExperience" :key="'we-'+idx" class="dynamic-item">
              <div class="item-header">
                <span class="item-index">#{{ idx + 1 }}</span>
                <button class="remove-btn" @click="removeWorkExp(idx)" v-if="f.workExperience.length > 1">删除</button>
              </div>
              <div class="form-grid two-col">
                <div class="form-item full">
                  <label>公司名称</label>
                  <input v-model="exp.company" type="text" placeholder="请输入公司名称" />
                </div>
                <div class="form-item">
                  <label>职位</label>
                  <input v-model="exp.position" type="text" placeholder="请输入职位" />
                </div>
                <div class="form-item">
                  <label>开始时间</label>
                  <input v-model="exp.startDate" type="month" />
                </div>
                <div class="form-item">
                  <label>结束时间</label>
                  <input v-model="exp.endDate" type="month" />
                </div>
                <div class="form-item full">
                  <label>工作内容描述</label>
                  <textarea v-model="exp.description" rows="3" placeholder="请描述工作内容和成果"></textarea>
                </div>
              </div>
            </div>
            <button class="add-btn" @click="addWorkExp">+ 添加工作经历</button>
          </div>
        </div>

        <div class="form-section">
          <h4 class="section-title"><span class="num">4</span> 项目经历</h4>
          <div class="dynamic-list">
            <div v-for="(proj, idx) in f.projectExperience" :key="'pe-'+idx" class="dynamic-item">
              <div class="item-header">
                <span class="item-index">#{{ idx + 1 }}</span>
                <button class="remove-btn" @click="removeProjectExp(idx)" v-if="f.projectExperience.length > 1">删除</button>
              </div>
              <div class="form-grid two-col">
                <div class="form-item full">
                  <label>项目名称</label>
                  <input v-model="proj.name" type="text" placeholder="请输入项目名称" />
                </div>
                <div class="form-item">
                  <label>担任角色</label>
                  <input v-model="proj.role" type="text" placeholder="如：后端开发负责人" />
                </div>
                <div class="form-item">
                  <label>开始时间</label>
                  <input v-model="proj.startDate" type="month" />
                </div>
                <div class="form-item">
                  <label>结束时间</label>
                  <input v-model="proj.endDate" type="month" />
                </div>
                <div class="form-item full">
                  <label>项目描述</label>
                  <textarea v-model="proj.description" rows="3" placeholder="请描述项目背景、你的职责和成果"></textarea>
                </div>
              </div>
            </div>
            <button class="add-btn" @click="addProjectExp">+ 添加项目经历</button>
          </div>
        </div>

        <div class="form-section">
          <h4 class="section-title"><span class="num">5</span> 专业技能</h4>
          <div class="skills-area">
            <div class="skill-tags-preview" v-if="f.skills.length > 0">
              <span v-for="(s, idx) in f.skills" :key="idx" class="preview-tag">
                {{ s }}
                <span class="tag-remove" @click="removeSkill(idx)">×</span>
              </span>
            </div>
            <div class="skill-input-row">
              <input
                v-model="newSkillInput"
                type="text"
                placeholder="输入技能后按回车添加，如：Java、Vue、MySQL"
                @keyup.enter="addSkill"
              />
              <button class="add-skill-btn" @click="addSkill">添加</button>
            </div>
          </div>
        </div>

        <div class="form-section">
          <h4 class="section-title"><span class="num">6</span> 自我评价</h4>
          <textarea
            v-model="f.selfEvaluation"
            rows="5"
            placeholder="简要介绍自己的优势、特点等..."
            class="eval-textarea"
          ></textarea>
        </div>

      </div>

      <div v-else class="view-area">
        <div class="view-section">
          <h4 class="view-title">基本信息</h4>
          <div class="view-grid">
            <div class="view-item"><span class="vl">姓名</span><span class="vv">{{ f.name || '-' }}</span></div>
            <div class="view-item"><span class="vl">性别</span><span class="vv">{{ f.gender || '-' }}</span></div>
            <div class="view-item"><span class="vl">年龄</span><span class="vv">{{ f.age ?? '-' }}</span></div>
            <div class="view-item"><span class="vl">电话</span><span class="vv">{{ f.phone || '-' }}</span></div>
            <div class="view-item full"><span class="vl">邮箱</span><span class="vv">{{ f.email || '-' }}</span></div>
          </div>
        </div>

        <div class="view-section">
          <h4 class="view-title">教育经历</h4>
          <div class="view-block">
            <p><strong>{{ f.education.school || '-' }}</strong> · {{ f.education.major || '-' }} · {{ f.education.degree || '-' }}</p>
            <p class="sub-text">{{ f.education.startDate || '-' }} ~ {{ f.education.endDate || '-' }}</p>
          </div>
        </div>

        <div class="view-section">
          <h4 class="view-title">工作经历</h4>
          <div class="view-block" v-for="(exp, idx) in filteredWorkExp" :key="'vw'+idx">
            <p><strong>{{ exp.company }}</strong> · {{ exp.position }} · {{ exp.startDate || '-' }} ~ {{ exp.endDate || '-' }}</p>
            <p class="sub-text">{{ exp.description }}</p>
          </div>
          <p class="empty-text" v-if="filteredWorkExp.length === 0">暂无工作经历</p>
        </div>

        <div class="view-section">
          <h4 class="view-title">项目经历</h4>
          <div class="view-block" v-for="(proj, idx) in filteredProjExp" :key="'vp'+idx">
            <p><strong>{{ proj.name }}</strong> · {{ proj.role || '-' }} · {{ proj.startDate || '-' }} ~ {{ proj.endDate || '-' }}</p>
            <p class="sub-text">{{ proj.description }}</p>
          </div>
          <p class="empty-text" v-if="filteredProjExp.length === 0">暂无项目经历</p>
        </div>

        <div class="view-section">
          <h4 class="view-title">专业技能</h4>
          <div class="skill-tags-view" v-if="f.skills.length > 0">
            <span v-for="(s, idx) in f.skills" :key="idx" class="view-tag">{{ s }}</span>
          </div>
          <p class="empty-text" v-else>暂无技能标签</p>
        </div>

        <div class="view-section">
          <h4 class="view-title">自我评价</h4>
          <p class="eval-text">{{ f.selfEvaluation || '-' }}</p>
        </div>
      </div>

      <div class="action-bar">
        <template v-if="isNew || editing">
          <button class="cancel-btn" @click="handleCancel">{{ isNew ? '返回列表' : '取消编辑' }}</button>
          <button class="submit-btn" @click="handleSubmit" :disabled="submitting">{{ submitting ? '提交中...' : (isNew ? '创建简历' : '保存修改') }}</button>
        </template>
      </div>
    </div>

    <div class="no-data" v-else-if="!loading">
      <p>未找到简历信息</p>
      <button class="back-link" @click="$router.push('/home/profile/resume')">← 返回列表</button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { getMyResumes, type ResumeItem } from '../api/job'
import { createResume, updateResume, deleteResume } from '../api/profile'
import { showMessage } from '../utils/message'

interface ResumeForm {
  title: string
  name: string
  gender: string
  age: number | null
  phone: string
  email: string
  education: {
    school: string
    major: string
    degree: string
    startDate: string
    endDate: string
  }
  workExperience: {
    company: string
    position: string
    startDate: string
    endDate: string
    description: string
  }[]
  projectExperience: {
    name: string
    role: string
    startDate: string
    endDate: string
    description: string
  }[]
  skills: string[]
  selfEvaluation: string
}

const route = useRoute()
const router = useRouter()

const loading = ref(true)
const submitting = ref(false)
const editing = ref(false)
const loaded = ref(false)
const newSkillInput = ref('')

const isNew = computed(() => route.params.id === 'create' || !route.params.id)

const filteredWorkExp = computed(() => f.workExperience.filter(e => e.company))
const filteredProjExp = computed(() => f.projectExperience.filter(p => p.name))

function emptyForm(): ResumeForm {
  return {
    title: '',
    name: '',
    gender: '',
    age: null,
    phone: '',
    email: '',
    education: { school: '', major: '', degree: '', startDate: '', endDate: '' },
    workExperience: [{ company: '', position: '', startDate: '', endDate: '', description: '' }],
    projectExperience: [{ name: '', role: '', startDate: '', endDate: '', description: '' }],
    skills: [],
    selfEvaluation: ''
  }
}

const f = reactive<ResumeForm>(emptyForm())

function parseContent(content: any): Partial<ResumeForm> {
  if (!content) return {}
  if (typeof content === 'string') {
    try { content = JSON.parse(content) } catch { return {} }
  }
  const obj = content as Record<string, any>
  return {
    name: obj.name || '',
    gender: obj.gender || '',
    age: obj.age ?? null,
    phone: obj.phone || '',
    email: obj.email || '',
    education: obj.education || { school: '', major: '', degree: '', startDate: '', endDate: '' },
    workExperience: Array.isArray(obj.workExperience) ? obj.workExperience : [{ company: '', position: '', startDate: '', endDate: '', description: '' }],
    projectExperience: Array.isArray(obj.projectExperience) ? obj.projectExperience : [{ name: '', role: '', startDate: '', endDate: '', description: '' }],
    skills: Array.isArray(obj.skills) ? obj.skills : [],
    selfEvaluation: obj.selfEvaluation || ''
  }
}

function buildJsonContent(): string {
  const data = {
    name: f.name,
    gender: f.gender,
    age: f.age,
    phone: f.phone,
    email: f.email,
    education: f.education,
    workExperience: f.workExperience.filter(e => e.company),
    projectExperience: f.projectExperience.filter(p => p.name),
    skills: f.skills,
    selfEvaluation: f.selfEvaluation
  }
  return JSON.stringify(data)
}

async function fetchDetail() {
  loading.value = true
  try {
    const id = Number(route.params.id)
    const res = await getMyResumes()
    if (res.code === 200) {
      const item = (res.data || []).find((r: ResumeItem) => r.id === id)
      if (item) {
        f.title = item.title || ''
        const parsed = parseContent(item.content)
        Object.assign(f, parsed as any)
        if (!parsed.workExperience?.length) {
          f.workExperience = [{ company: '', position: '', startDate: '', endDate: '', description: '' }]
        }
        if (!parsed.projectExperience?.length) {
          f.projectExperience = [{ name: '', role: '', startDate: '', endDate: '', description: '' }]
        }
        loaded.value = true
      }
    }
  } finally {
    loading.value = false
  }
}

function startEdit() {
  editing.value = true
}

function handleCancel() {
  if (isNew.value) {
    router.push('/home/profile/resume')
  } else {
    editing.value = false
    fetchDetail()
  }
}

async function handleSubmit() {
  if (!f.title.trim()) { showMessage('请输入简历标题', 'warning'); return }
  if (!f.name.trim()) { showMessage('请填写姓名', 'warning'); return }

  submitting.value = true
  try {
    const payload = { title: f.title, content: buildJsonContent() }
    let res
    if (!isNew.value) {
      res = await updateResume(Number(route.params.id), payload)
    } else {
      res = await createResume(payload)
    }
    if (res.code === 200) {
      showMessage(isNew.value ? '创建成功' : '修改成功', 'success')
      router.push('/home/profile/resume')
    }
  } finally {
    submitting.value = false
  }
}

async function handleDelete() {
  if (!confirm('确定要删除这份简历吗？')) return
  try {
    const res = await deleteResume(Number(route.params.id))
    if (res.code === 200) {
      showMessage('删除成功', 'success')
      router.push('/home/profile/resume')
    }
  } catch {}
}

function addWorkExp() {
  f.workExperience.push({ company: '', position: '', startDate: '', endDate: '', description: '' })
}
function removeWorkExp(idx: number) {
  f.workExperience.splice(idx, 1)
}
function addProjectExp() {
  f.projectExperience.push({ name: '', role: '', startDate: '', endDate: '', description: '' })
}
function removeProjectExp(idx: number) {
  f.projectExperience.splice(idx, 1)
}
function addSkill() {
  const val = newSkillInput.value.trim()
  if (!val) return
  if (!f.skills.includes(val)) f.skills.push(val)
  newSkillInput.value = ''
}
function removeSkill(idx: number) {
  f.skills.splice(idx, 1)
}

onMounted(() => {
  if (!isNew.value) {
    fetchDetail()
  } else {
    loaded.value = true
    loading.value = false
  }
})
</script>

<style scoped>
.resume-edit-page {
  max-width: 750px;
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

.form-body {
  background: #fff;
  border-radius: 8px;
  padding: 24px 28px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.form-scroll-area {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-section {
  margin-bottom: 24px;
}

.section-title {
  font-size: 15px;
  font-weight: 600;
  color: #333;
  margin-bottom: 14px;
  display: flex;
  align-items: center;
  gap: 8px;
}
.num {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 22px;
  height: 22px;
  border-radius: 50%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  font-size: 12px;
  font-weight: 700;
}

.form-grid {
  display: grid;
  gap: 12px;
}
.form-grid.two-col {
  grid-template-columns: 1fr 1fr;
}

.form-item {
  display: flex;
  flex-direction: column;
  gap: 5px;
}
.form-item.full {
  grid-column: 1 / -1;
}

.form-item label {
  font-size: 13px;
  color: #666;
  font-weight: 500;
}

.form-item input,
.form-item select,
.form-item textarea,
.eval-textarea {
  padding: 9px 13px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  box-sizing: border-box;
  font-family: inherit;
  transition: border-color 0.3s;
}
.form-item input:focus,
.form-item select:focus,
.form-item textarea:focus,
.eval-textarea:focus { border-color: #667eea; }
.form-item textarea,
.eval-textarea { resize: vertical; }

.single-block {
  background: #fafbfc;
  border: 1px solid #eef0f4;
  border-radius: 8px;
  padding: 16px 18px;
}

.dynamic-list {
  display: flex;
  flex-direction: column;
  gap: 14px;
}

.dynamic-item {
  background: #fafbfc;
  border: 1px solid #eef0f4;
  border-radius: 8px;
  padding: 16px 18px;
}

.item-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}
.item-index {
  font-size: 13px;
  font-weight: 600;
  color: #667eea;
}
.remove-btn {
  padding: 3px 12px;
  border: 1px solid #ffccc7;
  border-radius: 4px;
  background: #fff;
  color: #ff4d4f;
  font-size: 12px;
  cursor: pointer;
}
.remove-btn:hover { background: #fff2f0; }

.add-btn {
  padding: 8px 18px;
  border: 1px dashed #bbb;
  border-radius: 6px;
  background: transparent;
  color: #888;
  font-size: 13px;
  cursor: pointer;
  transition: all 0.3s;
}
.add-btn:hover {
  border-color: #667eea;
  color: #667eea;
  background: #f8faff;
}

.skills-area {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.skill-tags-preview {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.preview-tag {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  padding: 4px 12px;
  background: linear-gradient(135deg, #f0efff, #e8ecff);
  color: #667eea;
  border-radius: 14px;
  font-size: 13px;
  font-weight: 500;
}
.tag-remove {
  cursor: pointer;
  font-size: 16px;
  line-height: 1;
  opacity: 0.6;
}
.tag-remove:hover { opacity: 1; }

.skill-input-row {
  display: flex;
  gap: 8px;
}
.skill-input-row input {
  flex: 1;
  padding: 9px 13px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.3s;
}
.skill-input-row input:focus { border-color: #667eea; }

.add-skill-btn {
  padding: 9px 18px;
  white-space: nowrap;
  border: 1px solid #667eea;
  border-radius: 6px;
  background: #667eea;
  color: #fff;
  font-size: 13px;
  cursor: pointer;
  transition: opacity 0.3s;
}
.add-skill-btn:hover { opacity: 0.85; }

.view-area {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.view-section {
  padding-bottom: 18px;
  border-bottom: 1px solid #f5f5f5;
}
.view-section:last-child {
  border-bottom: none;
}

.view-title {
  font-size: 15px;
  font-weight: 600;
  color: #333;
  margin-bottom: 14px;
}

.view-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px 24px;
}
.view-item {
  display: flex;
  align-items: baseline;
  gap: 10px;
  font-size: 14px;
}
.view-item.full { grid-column: 1 / -1; }
.vl {
  color: #999;
  white-space: nowrap;
  font-size: 13px;
}
.vv { color: #444; }

.view-block {
  background: #fafbfc;
  border-radius: 8px;
  padding: 14px 18px;
  margin-bottom: 10px;
}
.view-block p {
  font-size: 14px;
  color: #444;
  margin: 0;
  line-height: 1.6;
}
.sub-text {
  font-size: 13px;
  color: #999;
  margin-top: 4px;
}

.skill-tags-view {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}
.view-tag {
  padding: 4px 14px;
  background: #f0efff;
  color: #667eea;
  border-radius: 14px;
  font-size: 13px;
}

.eval-text {
  font-size: 14px;
  line-height: 1.8;
  color: #555;
  white-space: pre-wrap;
}

.empty-text {
  color: #bbb;
  font-size: 13px;
  text-align: center;
  padding: 12px 0;
}

.action-bar {
  display: flex;
  justify-content: flex-end;
  gap: 10px;
  margin-top: 24px;
  padding-top: 20px;
  border-top: 1px solid #f0f0f0;
}

.cancel-btn {
  padding: 9px 24px;
  border: none;
  border-radius: 6px;
  background: #f0f0f0;
  color: #555;
  font-size: 14px;
  cursor: pointer;
}

.submit-btn {
  padding: 9px 24px;
  border: none;
  border-radius: 6px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  font-size: 14px;
  cursor: pointer;
  font-weight: 500;
}
.submit-btn:disabled { opacity: 0.6; cursor: not-allowed; }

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
