let container: HTMLDivElement | null = null

function getContainer() {
  if (!container) {
    container = document.createElement('div')
    container.style.cssText = 'position:fixed;top:20px;left:50%;transform:translateX(-50%);z-index:9999;display:flex;flex-direction:column;gap:10px;pointer-events:none;'
    document.body.appendChild(container)
  }
  return container
}

export function showMessage(msg: string, type: 'success' | 'error' | 'warning' = 'error', duration = 3000) {
  const box = document.createElement('div')
  const colors: Record<string, string> = {
    success: '#67c23a',
    error: '#f56c6c',
    warning: '#e6a23c'
  }
  const icons: Record<string, string> = {
    success: '✓',
    error: '✕',
    warning: '!'
  }
  box.style.cssText = `
    padding:12px 24px;border-radius:6px;color:#fff;font-size:14px;
    background:${colors[type]};box-shadow:0 4px 12px rgba(0,0,0,0.15);
    animation:msgIn 0.3s ease;pointer-events:auto;white-space:nowrap;
    display:flex;align-items:center;gap:8px;
  `
  box.innerHTML = `<span style="font-size:16px;font-weight:bold;">${icons[type]}</span><span>${msg}</span>`

  if (!document.querySelector('#msg-style')) {
    const style = document.createElement('style')
    style.id = 'msg-style'
    style.textContent = '@keyframes msgIn{from{opacity:0;transform:translateY(-16px)}to{opacity:1;transform:translateY(0)}}@keyframes msgOut{from{opacity:1}to{opacity:0;transform:translateY(-16px)}}'
    document.head.appendChild(style)
  }

  getContainer().appendChild(box)

  setTimeout(() => {
    box.style.animation = 'msgOut 0.3s ease forwards'
    setTimeout(() => box.remove(), 300)
  }, duration)
}
