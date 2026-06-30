import request from '../utils/request'
import { type ResumeItem } from './job'

export function createResume(data: { title: string; content: string }) {
  return request.post<any, any>('/resume', data)
}

export function updateResume(resumeId: number, data: { title: string; content: string }) {
  return request.put<any, any>(`/resume/${resumeId}`, data)
}

export function deleteResume(resumeId: number) {
  return request.delete<any, any>(`/resume/${resumeId}`)
}

export interface ApplicationItem {
  id: number
  job: {
    id: number
    title: string
    salaryMin: number
    salaryMax: number
    location: string
  }
  company: {
    id: number
    name: string
  }
  resumeId: number
  status: number
  statusText: string
  createdAt: string
  updatedAt: string
}

export interface ApplicationSearchParams {
  pageNum?: number
  pageSize?: number
  status?: number
}

export interface ApplicationSearchResult {
  pageNum: number
  pageSize: number
  total: number
  pages: number
  list: ApplicationItem[]
}

export function getMyApplications(params: ApplicationSearchParams) {
  return request.get<any, { code: number; msg: string; data: ApplicationSearchResult }>('/application/my-list', { params })
}

export interface InterviewItem {
  id: number
  job: {
    id: number
    title: string
  }
  company: {
    id: number
    name: string
  }
  interviewTime: string
  interviewLocation: string
  contactPerson: string
  contactPhone: string
  comment: string
  status: number | null
  statusText: string
  createdAt: string
}

export interface InterviewSearchParams {
  pageNum?: number
  pageSize?: number
  status?: number | null
}

export interface InterviewSearchResult {
  pageNum: number
  pageSize: number
  total: number
  pages: number
  list: InterviewItem[]
}

export function getMyInterviews(params: InterviewSearchParams) {
  return request.get<any, { code: number; msg: string; data: InterviewSearchResult }>('/interview/my-list', { params })
}

export function confirmInterview(interviewId: number) {
  return request.put<any, any>(`/interview/${interviewId}/status`)
}
