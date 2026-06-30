<template>
  <div class="home-content">
    <div class="hero-section">
      <div class="hero-text">
        <h1 class="hero-title">发现理想职位<br>开启职业新篇章</h1>
        <p class="hero-subtitle">连接优秀人才与卓越企业，让每一次求职都充满可能</p>
        <div class="hero-actions">
          <button class="btn-primary" @click="$router.push('/home/jobs')">浏览职位</button>
          <button class="btn-secondary" @click="$router.push('/home/companies')">探索公司</button>
        </div>
      </div>
      <div class="hero-stats">
        <div class="stat-card">
          <div class="stat-number">10,000+</div>
          <div class="stat-label">优质职位</div>
        </div>
        <div class="stat-card">
          <div class="stat-number">5,000+</div>
          <div class="stat-label">知名企业</div>
        </div>
        <div class="stat-card">
          <div class="stat-number">98%</div>
          <div class="stat-label">用户满意度</div>
        </div>
      </div>
    </div>

    <div class="features-section">
      <h2>为什么选择我们</h2>
      <div class="features-grid">
        <div class="feature-card">
          <div class="feature-icon">🎯</div>
          <h3>智能匹配</h3>
          <p>基于 AI 算法，精准推荐最适合您的职位机会</p>
        </div>
        <div class="feature-card">
          <div class="feature-icon">⚡</div>
          <h3>快速响应</h3>
          <p>企业平均 24 小时内回复，加速求职流程</p>
        </div>
        <div class="feature-card">
          <div class="feature-icon">🔒</div>
          <h3>隐私保护</h3>
          <p>严格的数据安全措施，保护您的个人信息</p>
        </div>
        <div class="feature-card">
          <div class="feature-icon">💼</div>
          <h3>专业服务</h3>
          <p>一对一职业顾问，提供个性化求职指导</p>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
</script>

<style scoped>
.home-content {
  max-width: 1200px;
  margin: 0 auto;
}

.hero-section {
  text-align: center;
  padding: 60px 20px 80px;
}

.hero-title {
  font-size: 48px;
  font-weight: 700;
  color: var(--text-primary);
  line-height: 1.2;
  margin-bottom: 20px;
  
  @media (max-width: 1024px) {
    font-size: 36px;
  }
}

.hero-subtitle {
  font-size: 18px;
  color: var(--text-secondary);
  max-width: 600px;
  margin: 0 auto 32px;
  line-height: 1.6;
}

.hero-actions {
  display: flex;
  gap: 16px;
  justify-content: center;
  flex-wrap: wrap;
}

.btn-primary,
.btn-secondary {
  padding: 14px 32px;
  border-radius: 10px;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.2s ease;
  border: none;
}

.btn-primary {
  background: var(--primary);
  color: white;
  
  &:hover {
    background: var(--primary-light);
    transform: translateY(-2px);
    box-shadow: var(--shadow-hover);
  }
}

.btn-secondary {
  background: white;
  color: var(--primary);
  border: 2px solid var(--primary);
  
  &:hover {
    background: var(--primary-bg);
    transform: translateY(-2px);
    box-shadow: var(--shadow-md);
  }
}

.hero-stats {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 24px;
  max-width: 800px;
  margin: 60px auto 0;
  
  @media (max-width: 768px) {
    grid-template-columns: 1fr;
    gap: 16px;
  }
}

.stat-card {
  background: white;
  padding: 28px 24px;
  border-radius: 12px;
  box-shadow: var(--shadow-sm);
  transition: all 0.2s ease;
  
  &:hover {
    box-shadow: var(--shadow-md);
    transform: translateY(-4px);
  }
}

.stat-number {
  font-family: var(--font-heading);
  font-size: 32px;
  font-weight: 700;
  color: var(--primary);
  margin-bottom: 8px;
}

.stat-label {
  font-size: 14px;
  color: var(--text-secondary);
  font-weight: 500;
}

.features-section {
  padding: 60px 20px;
}

.features-section h2 {
  text-align: center;
  margin-bottom: 48px;
  font-size: 32px;
  color: var(--text-primary);
}

.features-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
  gap: 24px;
}

.feature-card {
  background: white;
  padding: 32px 24px;
  border-radius: 12px;
  box-shadow: var(--shadow-sm);
  text-align: center;
  transition: all 0.2s ease;
  
  &:hover {
    box-shadow: var(--shadow-lg);
    transform: translateY(-4px);
  }
}

.feature-icon {
  font-size: 40px;
  margin-bottom: 16px;
}

.feature-card h3 {
  font-size: 18px;
  margin-bottom: 12px;
  color: var(--text-primary);
}

.feature-card p {
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.6;
  margin: 0;
}
</style>
