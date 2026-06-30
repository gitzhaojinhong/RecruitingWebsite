import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useUserStore = defineStore('user', () => {
  const token = ref<string>(localStorage.getItem('token') || '')
  const role = ref<number>(Number(localStorage.getItem('role')) || 0)
  const username = ref<string>(localStorage.getItem('username') || '')

  function setToken(newToken: string) {
    token.value = newToken
    localStorage.setItem('token', newToken)
  }

  function setUserInfo(name: string, r: number) {
    username.value = name
    role.value = r
    localStorage.setItem('username', name)
    localStorage.setItem('role', String(r))
  }

  function logout() {
    token.value = ''
    role.value = 0
    username.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('role')
    localStorage.removeItem('username')
  }

  return { token, role, username, setToken, setUserInfo, logout }
})
