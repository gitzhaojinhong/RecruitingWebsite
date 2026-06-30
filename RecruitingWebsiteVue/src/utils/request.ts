import axios from 'axios'
import { useUserStore } from '../stores/user'
import router from '../router'
import { showMessage } from './message'

const request = axios.create({
  baseURL: '/api',
  timeout: 10000
})

request.interceptors.request.use(
  (config) => {
    const userStore = useUserStore()
    if (userStore.token) {
      config.headers.Authorization = userStore.token
    }
    return config
  },
  (error) => Promise.reject(error)
)

request.interceptors.response.use(
  (response) => {
    const res = response.data
    if (res.code !== 200) {
      showMessage(res.msg || '请求失败', 'error')
      return Promise.reject(new Error(res.msg || '请求失败'))
    }
    return res
  },
  (error) => {
    if (error.response?.status === 401) {
      showMessage('登录已过期，请重新登录', 'warning')
      const userStore = useUserStore()
      userStore.logout()
      router.push('/login')
    } else {
      const errData = error.response?.data
      let errMsg = '网络异常，请稍后重试'
      if (errData) {
        errMsg = errData.message || errData.msg || errData.error || errMsg
        if (errData.path) {
          errMsg = `${errMsg} (${errData.path})`
        }
      }
      showMessage(errMsg, 'error')
    }
    return Promise.reject(error)
  }
)

export default request
