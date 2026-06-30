<template>
  <div class="personal-info">
    <div class="page-header">
      <h2>个人信息</h2>
      <button v-if="!editing" class="edit-btn" @click="startEdit">编 辑</button>
      <div v-else class="header-actions">
        <button class="save-btn" @click="handleSave" :disabled="saving">保 存</button>
        <button class="cancel-btn" @click="cancelEdit">取 消</button>
      </div>
    </div>

    <div class="info-card" v-if="userInfo">
      <div class="avatar-section">
        <img
          v-if="userInfo.avatar"
          :src="userInfo.avatar"
          class="avatar-img"
          alt="头像"
          @error="(e: Event) => (e.target as HTMLImageElement).src = ''"
        />
        <div v-else class="avatar-placeholder">
          {{ userInfo.name?.charAt(0) || userInfo.username?.charAt(0) }}
        </div>
      </div>

      <div class="form-grid">
        <div class="form-item">
          <label>用户名</label>
          <input v-model="formData.username" :disabled="!editing" type="text" />
        </div>
        <div class="form-item">
          <label>姓名</label>
          <input v-model="formData.name" :disabled="!editing" type="text" />
        </div>
        <div class="form-item">
          <label>手机号</label>
          <input v-model="formData.phone" :disabled="!editing" type="text" />
        </div>
        <div class="form-item">
          <label>邮箱</label>
          <input v-model="formData.email" :disabled="!editing" type="email" />
        </div>
        <div class="form-item full-width">
          <label>头像地址</label>
          <input v-model="formData.avatar" :disabled="!editing" type="text" placeholder="输入头像URL" />
        </div>
        <div class="form-item full-width" v-if="editing">
          <label>新密码</label>
          <input v-model="formData.password" type="password" placeholder="不修改请留空" />
        </div>
      </div>
    </div>

    <div class="loading-tip" v-else-if="loading">加载中...</div>
    <div class="empty-tip" v-else>暂无数据</div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, onMounted } from 'vue'
import { getUserInfo, updateUserInfo, type UserInfo } from '../api/user'
import { showMessage } from '../utils/message'

const loading = ref(true)
const editing = ref(false)
const saving = ref(false)

const userInfo = ref<UserInfo | null>(null)

const formData = reactive({
  username: '',
  name: '',
  phone: '',
  email: '',
  avatar: '',
  password: ''
})

async function fetchInfo() {
  loading.value = true
  try {
    const res = await getUserInfo()
    if (res.code === 200 && res.data) {
      userInfo.value = res.data
      formData.username = res.data.username || ''
      formData.name = res.data.name || ''
      formData.phone = res.data.phone || ''
      formData.email = res.data.email || ''
      formData.avatar = res.data.avatar || ''
    }
  } finally {
    loading.value = false
  }
}

function startEdit() {
  editing.value = true
}

function cancelEdit() {
  editing.value = false
  if (userInfo.value) {
    formData.username = userInfo.value.username || ''
    formData.name = userInfo.value.name || ''
    formData.phone = userInfo.value.phone || ''
    formData.email = userInfo.value.email || ''
    formData.avatar = userInfo.value.avatar || ''
  }
  formData.password = ''
}

async function handleSave() {
  saving.value = true
  try {
    const data: Record<string, any> = {
      username: formData.username,
      name: formData.name,
      phone: formData.phone,
      email: formData.email,
      avatar: formData.avatar
    }
    if (formData.password) {
      data.password = formData.password
    }
    const res = await updateUserInfo(data)
    if (res.code === 200) {
      showMessage('修改成功', 'success')
      editing.value = false
      formData.password = ''
      await fetchInfo()
    }
  } finally {
    saving.value = false
  }
}

onMounted(() => {
  fetchInfo()
})
</script>

<style scoped>
.personal-info {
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
.cancel-btn {
  padding: 7px 20px;
  border-radius: 6px;
  font-size: 13px;
  cursor: pointer;
  border: none;
  transition: opacity 0.3s;
}

.edit-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
}

.save-btn {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
}

.cancel-btn {
  background: #f0f0f0;
  color: #555;
}

.header-actions {
  display: flex;
  gap: 8px;
}

.info-card {
  background: #fff;
  border-radius: 8px;
  padding: 28px 30px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
}

.avatar-section {
  display: flex;
  justify-content: center;
  margin-bottom: 28px;
}

.avatar-img {
  width: 90px;
  height: 90px;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid #f0efff;
}

.avatar-placeholder {
  width: 90px;
  height: 90px;
  border-radius: 50%;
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

.form-item input {
  padding: 9px 14px;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 14px;
  outline: none;
  transition: border-color 0.3s;
  background: #fff;
}

.form-item input:focus:not(:disabled) {
  border-color: #667eea;
}

.form-item input:disabled {
  background: #fafafa;
  color: #555;
  cursor: default;
}

.loading-tip,
.empty-tip {
  text-align: center;
  padding: 60px 0;
  color: #aaa;
}
</style>
