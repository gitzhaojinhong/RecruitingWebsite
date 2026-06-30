import request from '../utils/request'

export interface HrApplicationItem {
  id: number
  job: {
    id: number
    title: string
    salaryMin: number
    salaryMax: number
    location: string
  }
  tag: string
  resumeId: number
  seekerName: string
  status: number
  statusText: string
  createdAt: string
  updatedAt: string
}

export interface HrApplicationListParams {
  pageNum?: number
  pageSize?: number
  keyword?: string
  tag?: number
  status?: number | null
}

export interface HrApplicationListResult {
  pageNum: number
  pageSize: number
  total: number
  pages: number
  list: HrApplicationItem[]
}

export function getHrApplicationList(params: HrApplicationListParams) {
  return request.get<any, { code: number; msg: string; data: HrApplicationListResult }>('/hr/applications', { params })
}

export interface HrApplicationDetail {
  id: number
  job: {
    id: number
    title: string
    salaryMin: number
    salaryMax: number
    location: string
    experience: string
    education: string
    headcount: number
  }
  tag: string
  resume: {
    id: number
    title: string
    content: string
    createdAt: string
    updatedAt: string
  }
  seekerName: string
  seekerPhone: string
  seekerEmail: string
  status: number
  statusText: string
  createdAt: string
  updatedAt: string
}

export function getHrApplicationDetail(applicationId: number) {
  return request.get<any, { code: number; msg: string; data: HrApplicationDetail }>(`/hr/applications/${applicationId}`)
}

export function updateApplicationStatus(applicationId: number, status: number) {
  return request.put<any, any>(`/hr/applications/${applicationId}/status`, { status })
}

export interface CreateInterviewData {
  applicationId: number
  interviewTime: string
  interviewLocation: string
  contactPerson: string
  contactPhone: string
}

export function createInterview(data: CreateInterviewData) {
  return request.post<any, any>('/hr/interviews', data)
}
