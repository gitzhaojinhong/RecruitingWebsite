import request from '../utils/request'

export interface CompanyItem {
  id: number
  name: string
  logo: string
  companyTag: string
  size: string
  address: string
  createdAt: string
}

export interface CompanySearchParams {
  pageNum?: number
  pageSize?: number
  keyword?: string
  tag?: number
  size?: string
  location?: string
}

export interface CompanySearchResult {
  pageNum: number
  pageSize: number
  total: number
  pages: number
  list: CompanyItem[]
}

export function searchCompanies(params: CompanySearchParams) {
  return request.get<any, { code: number; msg: string; data: CompanySearchResult }>('/company/search', { params })
}

export interface CompanyDetailData {
  id: number
  name: string
  logo: string
  companyTag: string
  size: string
  address: string
  description: string
}

export function getCompanyDetail(id: number) {
  return request.get<any, { code: number; msg: string; data: CompanyDetailData }>(`/company/${id}`)
}

export interface MyCompanyInfo {
  id: number
  tagId: number
  tagName: string
  name: string
  size: string
  address: string
  description: string
  logo: string
  hrId: number
  createdAt: string
  updatedAt: string
}

export function getMyCompany() {
  return request.get<any, { code: number; data: MyCompanyInfo }>('/company/mine')
}

export function createMyCompany(data: {
  tagId: number
  name: string
  size: string
  address: string
  description?: string
  logo?: string
}) {
  return request.post<any, any>('/company/mine', data)
}

export function updateMyCompany(data: {
  tagId?: number
  name?: string
  size?: string
  address?: string
  description?: string
  logo?: string
}) {
  return request.put<any, any>('/company/mine', data)
}

export interface CompanyTagItem {
  id: number
  tagName: string
}

export function getCompanyTagList() {
  return request.get<any, { code: number; data: CompanyTagItem[] }>('/company-tags/list')
}
