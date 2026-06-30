<template>
  <div class="job-create-page">
    <div class="page-header">
      <button class="back-btn" @click="$router.push('/hr/jobs')">← 返回列表</button>
      <h2>发布新岗位</h2>
    </div>

    <div class="form-body">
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

      <div class="action-bar">
        <button class="cancel-btn" @click="$router.push('/hr/jobs')">取 消</button>
        <button class="submit-btn" @click="handleSubmit" :disabled="submitting">{{ submitting ? '提交中...' : '确认发布' }}</button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { createHrJob, getJobTagList, type CreateJobData } from '../api/hrJob'
import { showMessage } from '../utils/message'

const router = useRouter()
const submitting = ref(false)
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

async function fetchTags() {
  try {
    const res = await getJobTagList()
    if (res.code === 200) {
      tagList.value = res.data || []
    }
  } catch {}
}

async function handleSubmit() {
  if (!form.title.trim()) { showMessage('请输入岗位标题', 'warning'); return }
  if (!form.salaryMin || !form.salaryMax) { showMessage('请输入薪资范围', 'warning'); return }
  if (!form.location.trim()) { showMessage('请输入工作地点', 'warning'); return }
  if (!form.headcount || form.headcount < 1) { showMessage('请输入正确的招聘人数', 'warning'); return }

  submitting.value = true
  try {
    const res = await createHrJob(form)
    if (res.code === 200) {
      showMessage('发布成功', 'success')
      router.push('/hr/jobs')
    }
  } finally {
    submitting.value = false
  }
}

onMounted(() => {
  fetchTags()
})
</script>

<style scoped>
.job-create-page {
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

.form-body {
  background: #fff;
  border-radius: 8px;
  padding: 28px 30px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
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
}
.submit-btn:disabled { opacity: 0.6; cursor: not-allowed; }
</style>
