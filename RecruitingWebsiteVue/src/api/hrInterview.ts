import request from '../utils/request'

export interface HrInterviewItem {
  id: number
  applicationId: number
  job: {
    id: number
    title: string
    salaryMin: number
    salaryMax: number
    location: string
  }
  tag: string
  seekerName: string
  seekerPhone: string
  interviewTime: string
  interviewLocation: string
  contactPerson: string
  contactPhone: string
  status: number | null
  statusText: string
  comment: string
  createdAt: string
}

export interface HrInterviewDetail {
  id: number
  applicationId: number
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
  seekerName: string
  seekerPhone: string
  seekerEmail: string
  resume: {
    id: number
    title: string
    content: string
    createdAt: string
    updatedAt: string
  }
  interviewTime: string
  interviewLocation: string
  contactPerson: string
  contactPhone: string
  comment: string
  status: number | null
  statusText: string
  createdAt: string
  updatedAt: string
}

export interface HrInterviewListResponse {
  pageNum: number
  pageSize: number
  total: number
  pages: number
  list: HrInterviewItem[]
}

export function getHrInterviewList(params: {
  pageNum?: number
  pageSize?: number
  keyword?: string
  tag?: number
  status?: number
}) {
  return request.get<any, { code: number; data: HrInterviewListResponse }>('/hr/interviews', { params })
}

export function getHrInterviewDetail(interviewId: number) {
  return request.get<any, { code: number; data: HrInterviewDetail }>(`/hr/interviews/${interviewId}`)
}

export function updateHrInterviewInfo(interviewId: number, data: {
  interviewTime: string
  interviewLocation: string
  contactPerson: string
  contactPhone: string
}) {
  return request.put<any, { code: number }>(`/hr/interviews/${interviewId}`, data)
}

export function updateHrInterviewResult(interviewId: number, data: {
  status: number
  comment?: string
}) {
  return request.put<any, { code: number }>(`/hr/interviews/${interviewId}/result`, data)
}
