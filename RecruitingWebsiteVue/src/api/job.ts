import request from '../utils/request'

export interface JobItem {
  id: number
  title: string
  salaryMin: number
  salaryMax: number
  location: string
  experience: string
  education: string
  headcount: number
  description: string
  tags: string[]
  company: {
    id: number
    name: string
    logo: string
    size: string
  }
  updatedAt: string
}

export interface JobSearchParams {
  pageNum?: number
  pageSize?: number
  keyword?: string
  location?: string
  experience?: string
  education?: string
  salaryMin?: number
  salaryMax?: number
  tag?: number
  companyId?: number
}

export interface JobSearchResult {
  pageNum: number
  pageSize: number
  total: number
  pages: number
  list: JobItem[]
}

export function searchJobs(params: JobSearchParams) {
  return request.get<any, { code: number; msg: string; data: JobSearchResult }>('/job/search', { params })
}

export interface ResumeItem {
  id: number
  title: string
  content: string
  createdAt: string
  updatedAt: string
}

export function getMyResumes() {
  return request.get<any, { code: number; msg: string; data: ResumeItem[] }>('/resume/my-list')
}

export function applyJob(data: { jobId: number; resumeId: number }) {
  return request.post<any, any>('/application', data)
}
