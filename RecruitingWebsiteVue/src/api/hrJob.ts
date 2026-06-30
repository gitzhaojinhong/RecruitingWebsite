import request from '../utils/request'

export interface HrJobItem {
  id: number
  tagId: number
  tag: string
  title: string
  salaryMin: number
  salaryMax: number
  location: string
  experience: string
  education: string
  headcount: number
  description: string
  requirements: string
  createdAt: string
  updatedAt: string
}

export interface HrJobListParams {
  pageNum?: number
  pageSize?: number
  keyword?: string
  tag?: number
}

export interface HrJobListResult {
  pageNum: number
  pageSize: number
  total: number
  pages: number
  list: HrJobItem[]
}

export function getHrJobList(params: HrJobListParams) {
  return request.get<any, { code: number; msg: string; data: HrJobListResult }>('/job/list', { params })
}

export function getHrJobDetail(jobId: number) {
  return request.get<any, { code: number; msg: string; data: HrJobItem }>(`/job/${jobId}`)
}

export interface CreateJobData {
  tagId: number
  title: string
  salaryMin: number
  salaryMax: number
  location: string
  experience: string
  education: string
  headcount: number
  description: string
  requirements: string
}

export function createHrJob(data: CreateJobData) {
  return request.post<any, any>('/job', data)
}

export function updateHrJob(jobId: number, data: CreateJobData) {
  return request.put<any, any>(`/job/${jobId}`, data)
}

export function deleteHrJob(jobId: number) {
  return request.delete<any, any>(`/job/${jobId}`)
}

export interface JobTag {
  id: number
  tagName: string
}

export function getJobTagList() {
  return request.get<any, { code: number; msg: string; data: JobTag[] }>('/job-tags/list')
}
