<template>
  <div id="app">
    <nav class="navbar">
      <div class="container">
        <h1 class="logo">学生成绩管理系统</h1>
        <ul class="nav-menu">
          <li><router-link to="/" class="nav-link">首页</router-link></li>
          <li><router-link to="/students" class="nav-link">学生管理</router-link></li>
          <li><router-link to="/courses" class="nav-link">课程管理</router-link></li>
          <li><router-link to="/grades" class="nav-link">成绩管理</router-link></li>
          <li><router-link to="/departments" class="nav-link">院系管理</router-link></li>
          <li><router-link to="/reports" class="nav-link">统计分析</router-link></li>
        </ul>
      </div>
    </nav>
    <main class="main-content">
      <router-view></router-view>
    </main>
    <footer class="footer">
      <p>© 2026 学生成绩管理系统</p>
    </footer>
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'PingFang SC', 'Microsoft YaHei', 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  line-height: 1.6;
  color: #333;
  background: #f5f5f5;
}

#app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.navbar {
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 50%, #0f3460 100%);
  color: white;
  padding: 1rem 0;
  box-shadow: 0 4px 20px rgba(0,0,0,0.15);
  position: sticky;
  top: 0;
  z-index: 100;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.logo {
  font-size: 1.4rem;
  font-weight: 600;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.nav-menu {
  display: flex;
  list-style: none;
  gap: 1rem;
}

.nav-link {
  color: rgba(255,255,255,0.85);
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s;
  padding: 0.6rem 1.2rem;
  border-radius: 8px;
  display: flex;
  align-items: center;
  gap: 0.4rem;
}

.nav-link:hover,
.nav-link.router-link-active {
  background: rgba(255,255,255,0.15);
  color: white;
  transform: translateY(-2px);
}

.main-content {
  flex: 1;
  max-width: 1200px;
  margin: 0 auto;
  padding: 2rem 20px;
  width: 100%;
}

.footer {
  background: linear-gradient(135deg, #1a1a2e 0%, #16213e 100%);
  color: rgba(255,255,255,0.7);
  text-align: center;
  padding: 1.5rem 0;
  margin-top: auto;
}

.footer p {
  font-size: 0.9rem;
}

@media (max-width: 768px) {
  .nav-menu {
    gap: 0.5rem;
    font-size: 0.85rem;
  }
  
  .nav-link {
    padding: 0.5rem 0.8rem;
  }
  
  .logo {
    font-size: 1.1rem;
  }
  
  .main-content {
    padding: 1.5rem 20px;
  }
}
</style>