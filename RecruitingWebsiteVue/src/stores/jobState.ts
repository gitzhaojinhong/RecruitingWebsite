const KEY = '__job_detail_data__'

export function saveJobData(job: any) {
  const str = JSON.stringify(job)
  console.log('[jobState] saveJobData, length:', str.length)
  console.log('[jobState] saveJobData, preview:', str.substring(0, 200))
  sessionStorage.setItem(KEY, str)
}

export function loadJobData(): any {
  const raw = sessionStorage.getItem(KEY)
  console.log('[jobState] loadJobData, raw:', raw ? raw.substring(0, 200) : 'NULL')
  if (!raw) return null
  try {
    const parsed = JSON.parse(raw)
    console.log('[jobState] loadJobData, parsed keys:', Object.keys(parsed))
    console.log('[jobState] loadJobData, title:', parsed.title, 'salaryMin:', parsed.salaryMin)
    return parsed
  } catch (e) {
    console.error('[jobState] loadJobData parse error:', e)
    return null
  }
}
