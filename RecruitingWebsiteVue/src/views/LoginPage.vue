<template>
  <div class="login-container">
    <div class="login-card">
      <div class="login-header">
        <div class="logo">
          <span class="logo-icon">💼</span>
        </div>
        <h2>{{ isLogin ? '欢迎回来' : '创建账号' }}</h2>
        <p class="subtitle">{{ isLogin ? '登录您的账户以继续' : '注册新账户开始求职之旅' }}</p>
      </div>

      <form @submit.prevent="handleSubmit">
        <div class="form-group">
          <label for="username">用户名</label>
          <input
            id="username"
            v-model="formData.username"
            type="text"
            placeholder="请输入用户名"
            required
          />
        </div>

        <div class="form-group">
          <label for="password">密码</label>
          <input
            id="password"
            v-model="formData.password"
            type="password"
            placeholder="请输入密码"
            required
          />
        </div>

        <div class="form-group">
          <label>登录身份</label>
          <div class="role-radio-group">
            <label class="radio-item" :class="{ active: formData.role === 1 }">
              <input type="radio" v-model="formData.role" :value="1" />
              <span>应聘者</span>
            </label>
            <label class="radio-item" :class="{ active: formData.role === 2 }">
              <input type="radio" v-model="formData.role" :value="2" />
              <span>企业 HR</span>
            </label>
          </div>
        </div>

        <button type="submit" class="submit-btn" :disabled="loading">
          {{ loading ? (isLogin ? '登录中...' : '注册中...') : (isLogin ? '登 录' : '注 册') }}
        </button>
      </form>

      <p class="switch-mode">
        <span>{{ isLogin ? '还没有账号？' : '已有账号？' }}</span>
        <a @click.prevent="toggleMode">{{ isLogin ? '立即注册' : '返回登录' }}</a>
      </p>
    </div>
  </div>
</template>

<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '../stores/user'
import { loginApi, registerApi } from '../api/user'

const router = useRouter()
const userStore = useUserStore()

const isLogin = ref(true)
const loading = ref(false)

const formData = reactive({
  username: '',
  password: '',
  role: 1
})

function toggleMode() {
  isLogin.value = !isLogin.value
}

async function handleSubmit() {
  if (!formData.username || !formData.password) return
  loading.value = true
  try {
    if (isLogin.value) {
      const res = await loginApi({
        username: formData.username,
        password: formData.password,
        role: formData.role
      })
      if (res.code === 200) {
        userStore.setToken(res.data.token)
        userStore.setUserInfo(formData.username, formData.role)
        router.push(formData.role === 2 ? '/hr/jobs' : '/home')
      }
    } else {
      const res = await registerApi({
        username: formData.username,
        password: formData.password,
        role: formData.role
      })
      if (res.code === 200) {
        isLogin.value = true
      }
    }
  } finally {
    loading.value = false
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, var(--primary-bg) 0%, var(--bg-light) 50%, #E0F2FE 100%);
  padding: 20px;
}

.login-card {
  background: white;
  padding: 48px 40px;
  border-radius: 16px;
  box-shadow: var(--shadow-lg);
  width: 100%;
  max-width: 420px;
  
  @media (max-width: 480px) {
    padding: 32px 24px;
  }
}

.login-header {
  text-align: center;
  margin-bottom: 32px;
}

.logo {
  width: 64px;
  height: 64px;
  background: var(--primary-bg);
  border-radius: 16px;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  margin-bottom: 20px;
}

.logo-icon {
  font-size: 32px;
}

.login-header h2 {
  font-size: 28px;
  color: var(--text-primary);
  margin-bottom: 8px;
}

.subtitle {
  font-size: 14px;
  color: var(--text-muted);
  margin: 0;
}

.form-group {
  margin-bottom: 24px;
}

.form-group label {
  display: block;
  margin-bottom: 8px;
  color: var(--text-primary);
  font-size: 14px;
  font-weight: 600;
}

.form-group input[type="text"],
.form-group input[type="password"] {
  width: 100%;
  padding: 12px 16px;
  border: 1.5px solid var(--border-color);
  border-radius: 10px;
  font-size: 15px;
  transition: all 0.2s ease;
  background: white;

  &::placeholder {
    color: var(--text-muted);
  }

  &:focus {
    border-color: var(--primary);
    box-shadow: 0 0 0 3px rgba(3, 105, 161, 0.1);
  }
}

.role-radio-group {
  display: flex;
  gap: 12px;
  padding: 4px;
  background: var(--bg-light);
  border-radius: 10px;
}

.radio-item {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 6px;
  padding: 12px 16px;
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  color: var(--text-secondary);
  border-radius: 8px;
  transition: all 0.2s ease;
  position: relative;

  input[type="radio"] {
    position: absolute;
    opacity: 0;
    width: 0;
    height: 0;
  }

  &.active {
    background: white;
    color: var(--primary);
    box-shadow: var(--shadow-sm);
  }

  &:hover:not(.active) {
    color: var(--text-primary);
  }
}

.submit-btn {
  width: 100%;
  padding: 14px;
  background: var(--primary);
  color: white;
  border: none;
  border-radius: 10px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s ease;
  margin-top: 8px;

  &:hover:not(:disabled) {
    background: var(--primary-light);
    transform: translateY(-1px);
    box-shadow: var(--shadow-md);
  }

  &:disabled {
    opacity: 0.6;
    cursor: not-allowed;
    
    &:hover {
      transform: none;
      box-shadow: none;
    }
  }
}

.switch-mode {
  text-align: center;
  margin-top: 24px;
  font-size: 14px;
  color: var(--text-muted);

  a {
    color: var(--primary);
    font-weight: 600;
    cursor: pointer;
    margin-left: 4px;

    &:hover {
      text-decoration: underline;
    }
  }
}
</style>
