<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>

<style>
:root {
  /* 主色调 */
  --primary-color: #15B9AA;
  --primary-light: #A8E6CF;
  --primary-dark: #0D8A80;
  --accent-color: #FF8C69;
  
  /* 背景色 */
  --bg-light: #F5F7FA;
  --bg-dark: #1a1a2e;
  
  /* 文字色 */
  --text-primary: #2C3E50;
  --text-secondary: #7F8C8D;
  --text-light: #FFFFFF;
  --text-dark: #E8E8E8;
  
  /* 玻璃态变量 - iOS 26液态玻璃风 */
  --glass-bg: rgba(255, 255, 255, 0.75);
  --glass-bg-dark: rgba(30, 30, 50, 0.85);
  --glass-blur: blur(24px);
  --glass-border: rgba(255, 255, 255, 0.4);
  --glass-shadow: 0 8px 32px rgba(0, 0, 0, 0.08), 0 2px 8px rgba(0, 0, 0, 0.04);
  
  /* 圆角 - iOS 26风格 */
  --radius-sm: 12px;
  --radius-md: 16px;
  --radius-lg: 24px;
  --radius-xl: 32px;
  
  /* 间距 - padding用16px基数，margin用8px/16px/24px阶梯 */
  --spacing-xs: 8px;
  --spacing-sm: 16px;
  --spacing-md: 24px;
  --spacing-lg: 32px;
  --spacing-xl: 48px;
}

* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'Noto Sans SC', 'Microsoft YaHei', sans-serif;
  background: linear-gradient(135deg, #F5F7FA 0%, #E8F4F8 100%);
  min-height: 100vh;
  transition: all 0.3s ease;
}

body.dark-mode {
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%);
}

/* 玻璃态效果 - iOS 26液态玻璃风 */
.glass {
  background: var(--glass-bg);
  backdrop-filter: var(--glass-blur);
  -webkit-backdrop-filter: var(--glass-blur);
  border: 1px solid var(--glass-border);
  border-radius: var(--radius-lg);
  box-shadow: var(--glass-shadow);
  transition: all 0.3s ease;
}

.glass:hover {
  box-shadow: 0 12px 40px rgba(0, 0, 0, 0.12), 0 4px 12px rgba(0, 0, 0, 0.06);
}

.dark-mode .glass {
  background: var(--glass-bg-dark);
  border-color: rgba(255, 255, 255, 0.1);
}

/* 标题字体 - 思源宋体 */
.title-font {
  font-family: 'Noto Serif SC', 'STSong', 'SimSun', serif;
  font-weight: 600;
}

/* 正文字体 - 思源黑体 */
.body-font {
  font-family: 'Noto Sans SC', 'Microsoft YaHei', 'SimHei', sans-serif;
}

/* 滚动条样式 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background: transparent;
}

::-webkit-scrollbar-thumb {
  background: rgba(21, 185, 170, 0.3);
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background: rgba(21, 185, 170, 0.5);
}

.dark-mode ::-webkit-scrollbar-thumb {
  background: rgba(255, 255, 255, 0.2);
}

.dark-mode ::-webkit-scrollbar-thumb:hover {
  background: rgba(255, 255, 255, 0.3);
}

/* 按钮样式 */
.btn-primary {
  background: linear-gradient(135deg, #15B9AA 0%, #0D8A80 100%);
  color: white;
  border: none;
  border-radius: var(--radius-md);
  padding: var(--spacing-sm) var(--spacing-md);
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-primary:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(21, 185, 170, 0.4);
}

.btn-accent {
  background: linear-gradient(135deg, #FF8C69 0%, #E57350 100%);
  color: white;
  border: none;
  border-radius: var(--radius-md);
  padding: var(--spacing-sm) var(--spacing-md);
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s ease;
}

.btn-accent:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(255, 140, 105, 0.4);
}
</style>