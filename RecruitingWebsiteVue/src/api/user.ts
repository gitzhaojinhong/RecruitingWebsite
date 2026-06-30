import request from '../utils/request'

export interface UserInfo {
  id: number
  role: number
  username: string
  password: string
  name: string
  phone: string
  email: string
  avatar: string
}

export function loginApi(data: { username: string; password: string; role: number }) {
  return request.post<any, { code: number; msg: string; data: { token: string } }>('/user/login', data)
}

export function registerApi(data: { username: string; password: string; role: number }) {
  return request.post<any, any>('/user/register', data)
}

export function getUserInfo() {
  return request.get<any, { code: number; msg: string; data: UserInfo }>('/user/info')
}

export function updateUserInfo(data: Partial<UserInfo>) {
  return request.put<any, any>('/user/info', data)
}
