<template>
  <div class="company-info-page">
    <div class="page-header">
      <h2>企业信息</h2>
      <button v-if="!editing && hasCompany" class="edit-btn" @click="startEdit">编 辑</button>
      <div v-else-if="hasCompany" class="header-actions">
        <button class="save-btn" @click="handleSave" :disabled="saving">保 存</button>
        <button class="cancel-btn" @click="cancelEdit">取 消</button>
      </div>
    </div>

    <div class="info-card" v-if="hasCompany && companyInfo">
      <div class="logo-section">
        <img
          v-if="companyInfo.logo"
          :src="companyInfo.logo"
          class="logo-img"
          alt="企业Logo"
          @error="(e: Event) => (e.target as HTMLImageElement).src = ''"
        />
        <div v-else class="logo-placeholder">{{ companyInfo.name?.charAt(0) || '企' }}</div>
      </div>

      <div class="form-grid">
        <div class="form-item">
          <label>企业名称</label>
          <input v-model="formData.name" :disabled="!editing" type="text" />
        </div>
        <div class="form-item">
          <label>企业标签</label>
          <select v-model="formData.tagId" :disabled="!editing">
            <option value="">请选择</option>
            <option v-for="t in tagList" :key="t.id" :value="t.id">{{ t.tagName }}</option>
          </select>
        </div>
        <div class="form-item">
          <label>企业规模</label>
          <select v-model="formData.size" :disabled="!editing">
            <option value="">请选择</option>
            <option value="0~49人">0~49人</option>
            <option value="50~99人">50~99人</option>
            <option value="100~499人">100~499人</option>
            <option value="500~999人">500~999人</option>
            <option value="1000人以上">1000人以上</option>
          </select>
        </div>
        <div class="form-item full-width">
          <label>公司地址</label>
          <input v-model="formData.address" :disabled="!editing" type="text" placeholder="请输入公司地址" />
        </div>
        <div class="form-item full-width">
          <label>企业简介</label>
          <textarea v-model="formData.description" :disabled="!editing" rows="4" placeholder="请输入企业简介"></textarea>
        </div>
        <div class="form-item full-width">
          <label>Logo地址</label>
          <input v-model="formData.logo" :disabled="!editing" type="text" placeholder="输入Logo URL" />
        </div>
      </div>
    </div>

    <div class="create-card" v-else-if="!hasCompany && !loading">
      <h3>您还没有创建企业信息</h3>
      <p>创建企业信息后即可发布岗位、管理面试等操作</p>
      <button class="create-btn" @click="startCreate">创建企业</button>

      <div v-if="creating" class="create-form">
        <div class="form-grid">
          <div class="form-item">
            <label>企业名称 <span class="required">*</span></label>
            <input v-model="formData.name" type="text" placeholder="如：某某科技有限公司" />
          </div>
          <div class="form-item">
            <label>企业标签 <span class="required">*</span></label>
            <select v-model="formData.tagId">
              <option value="">请选择</option>
              <option v-for="t in tagList" :key="t.id" :value="t.id">{{ t.tagName }}</option>
            </select>
          </div>
          <div class="form-item">
            <label>企业规模 <span class="required">*</span></label>
            <select v-model="formData.size">
              <option value="">请选择</option>
              <option value="0~49人">0~49人</option>
              <option value="50~99人">50~99人</option>
              <option value="100~499人">100~499人</option>
              <option value="500~999人">500~999人</option>
              <option value="1000人以上">1000人以上</option>
            </select>
          </div>
          <div class="form-item full-width">
            <label>公司地址 <span class="required">*</span></label>
            <input v-model="formData.address" type="text" placeholder="请输入公司地址" />
          </div>
          <div class="form-item full-width">
            <label>企业简介</label>
            <textarea v-model="formData.description" rows="4" placeholder="请输入企业简介（选填）"></textarea>
          </div>
          <div class="form-item full-width">
            <label>Logo地址</label>
            <input v-model="formData.logo" type="text" placeholder="输入Logo URL（选填）" />
          </div>
        </div>
        <div class="form-actions">
          <button class="submit-btn" @click="handleCreate" :disabled="saving">
            {{ saving ? '创建中...' : '确认创建' }}
          </button>
          <button class="cancel-form-btn" @click="cancelCreate">取消</button>
        </div>
      </div>
    </div>

    <div class="loading-tip" v-else-if="loading">加载中...</div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getMyCompany, createMyCompany, updateMyCompany, getCompanyTagList, type MyCompanyInfo } from '../api/company'
import { showMessage } from '../utils/message'

const loading = ref(true)
const editing = ref(false)
const creating = ref(false)
const saving = ref(false)
const hasCompany = ref(false)

const companyInfo = ref<MyCompanyInfo | null>(null)
const tagList = ref<{ id: number; tagName: string }[]>([])

const formData = reactive({
  name: '',
  tagId: '' as any,
  size: '',
  address: '',
  description: '',
  logo: ''
})

onMounted(() => {
  fetchTags()
  fetchCompany()
})

async function fetchTags() {
  try {
    const res = await getCompanyTagList()
    if (res.code === 200) {
      tagList.value = res.data || []
    }
  } catch (e) {
    console.error('获取标签失败', e)
  }
}

async function fetchCompany() {
  loading.value = true
  try {
    const res = await getMyCompany()
    if (res.code === 200 && res.data) {
      companyInfo.value = res.data
      hasCompany.value = true
      formData.name = res.data.name || ''
      formData.tagId = res.data.tagId || ''
      formData.size = res.data.size || ''
      formData.address = res.data.address || ''
      formData.description = res.data.description || ''
      formData.logo = res.data.logo || ''
    } else {
      hasCompany.value = false
    }
  } catch (e) {
    hasCompany.value = false
  } finally {
    loading.value = false
  }
}

function startEdit() {
  editing.value = true
}

function cancelEdit() {
  editing.value = false
  if (companyInfo.value) {
    formData.name = companyInfo.value.name || ''
    formData.tagId = companyInfo.value.tagId || ''
    formData.size = companyInfo.value.size || ''
    formData.address = companyInfo.value.address || ''
    formData.description = companyInfo.value.description || ''
    formData.logo = companyInfo.value.logo || ''
  }
}

async function handleSave() {
  if (!formData.name || !formData.size || !formData.address) {
    showMessage('请填写完整必填信息', 'warning')
    return
  }

  saving.value = true
  try {
    const data: Record<string, any> = {
      name: formData.name,
      tagId: Number(formData.tagId),
      size: formData.size,
      address: formData.address
    }
    if (formData.description) data.description = formData.description
    if (formData.logo) data.logo = formData.logo

    const res = await updateMyCompany(data)
    if (res.code === 200) {
      showMessage('修改成功', 'success')
      editing.value = false
      await fetchCompany()
    }
  } finally {
    saving.value = false
  }
}

function startCreate() {
  creating.value = true
}

function cancelCreate() {
  creating.value = false
  resetForm()
}

function resetForm() {
  formData.name = ''
  formData.tagId = ''
  formData.size = ''
  formData.address = ''
  formData.description = ''
  formData.logo = ''
}

async function handleCreate() {
  if (!formData.name || !formData.tagId || !formData.size || !formData.address) {
    showMessage('请填写完整必填信息', 'warning')
    return
  }

  saving.value = true
  try {
    const data: Record<string, any> = {
      tagId: Number(formData.tagId),
      name: formData.name,
      size: formData.size,
      address: formData.address
    }
    if (formData.description) data.description = formData.description
    if (formData.logo) data.logo = formData.logo

    const res = await createMyCompany(data)
    if (res.code === 200) {
      showMessage('创建成功', 'success')
      creating.value = false
      await fetchCompany()
    }
  } finally {
    saving.value = false
  }
}
</script>

<style scoped>
.company-info-page {
  max-width: 700px;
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

.edit-btn,
.save-btn,
.cancel-btn,
.create-btn,
.submit-btn,
.cancel-form-btn {
  padding: 7px 20px;
  border-radius: 6px;
  font-size: 13px;
  cursor: pointer;
  border: none;
  transition: opacity 0.3s;
}

.edit-btn,
.save-btn,
.submit-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
}

.create-btn {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
  color: #fff;
  padding: 10px 28px;
  font-size: 14px;
  margin-top: 12px;
}

.cancel-btn,
.cancel-form-btn {
  background: #f0f0f0;
  color: #555;
}

.header-actions,
.form-actions {
  display: flex;
  gap: 8px;
}

.info-card,
.create-card {
  background: #fff;
  border-radius: 8px;
  padding: 28px 30px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.create-card h3 {
  font-size: 18px;
  color: #333;
  margin-bottom: 8px;
}

.create-card p {
  font-size: 14px;
  color: #888;
  margin-bottom: 16px;
}

.create-form {
  margin-top: 24px;
  padding-top: 20px;
  border-top: 1px solid #f0f0f0;
}

.logo-section {
  display: flex;
  justify-content: center;
  margin-bottom: 28px;
}

.logo-img {
  width: 90px;
  height: 90px;
  border-radius: 12px;
  object-fit: cover;
  border: 3px solid #f0efff;
}

.logo-placeholder {
  width: 90px;
  height: 90px;
  border-radius: 12px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  font-size: 36px;
  font-weight: 700;
  display: flex;
  align-items: center;
  justify-content: center;
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.form-item {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.form-item.full-width {
  grid-column: 1 / -1;
}

.form-item label {
  font-size: 13px;
  color: #666;
  font-weight: 500;
}

.required {
  color: #ff4d4f;
}

.form-item input,
.form-item select,
.form-item textarea {
  padding: 9px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.3s;
  background: #fff;
}

.form-item input:focus:not(:disabled),
.form-item select:focus:not(:disabled),
.form-item textarea:focus:not(:disabled) {
  border-color: #667eea;
}

.form-item input:disabled,
.form-item select:disabled,
.form-item textarea:disabled {
  background: #fafafa;
  color: #555;
  cursor: default;
}

.form-item textarea {
  resize: vertical;
}

.loading-tip {
  text-align: center;
  padding: 60px 0;
  color: #aaa;
}
</style>
