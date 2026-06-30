import request from '../utils/request'

export function confirmInterview(interviewId: number) {
  return request.put<any, any>(`/interview/${interviewId}/status`)
}

export function abandonInterview(interviewId: number) {
  return request.put<any, any>(`/interview/${interviewId}/abandon`)
}
