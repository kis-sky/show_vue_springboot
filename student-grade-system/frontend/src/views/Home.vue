<template>
  <div class="home">
    <div class="hero">
      <h1>学生成绩管理系统</h1>
      <p>高效管理学生信息、课程和成绩</p>
    </div>
    
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon">👨‍🎓</div>
        <div class="stat-content">
          <h3>学生总数</h3>
          <p class="stat-number">{{ studentCount }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon">📚</div>
        <div class="stat-content">
          <h3>课程总数</h3>
          <p class="stat-number">{{ courseCount }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon">🏫</div>
        <div class="stat-content">
          <h3>院系总数</h3>
          <p class="stat-number">{{ departmentCount }}</p>
        </div>
      </div>
      <div class="stat-card">
        <div class="stat-icon">📊</div>
        <div class="stat-content">
          <h3>成绩记录</h3>
          <p class="stat-number">{{ gradeCount }}</p>
        </div>
      </div>
    </div>
    
    <div class="recent-activities">
      <h2>最近活动</h2>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="error" class="error">{{ error }}</div>
      <div v-else-if="activities.length === 0" class="empty">暂无活动记录</div>
      <div v-else class="activity-list">
        <div v-for="activity in activities" :key="activity.id" class="activity-item">
          <div class="activity-icon">{{ getActivityIcon(activity.type) }}</div>
          <div class="activity-content">
            <p>{{ activity.description }}</p>
            <span class="activity-time">{{ formatTime(activity.createdAt) }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { gradeApi } from '../api';

export default {
  name: 'Home',
  data() {
    return {
      studentCount: 0,
      courseCount: 0,
      departmentCount: 0,
      gradeCount: 0,
      activities: [],
      loading: true,
      error: null
    };
  },
  async mounted() {
    try {
      // 获取统计数据
      const students = await gradeApi.getStudents();
      const courses = await gradeApi.getCourses();
      const departments = await gradeApi.getDepartments();
      const grades = await gradeApi.getGrades();
      
      this.studentCount = students.length;
      this.courseCount = courses.length;
      this.departmentCount = departments.length;
      this.gradeCount = grades.length;
      
      // 获取最近活动
      const activityData = await gradeApi.getRecentActivities();
      this.activities = activityData;
    } catch (error) {
      console.error('Error fetching data:', error);
      this.error = '获取数据失败';
    } finally {
      this.loading = false;
    }
  },
  methods: {
    getActivityIcon(type) {
      switch (type) {
        case 'add_student':
          return '👨‍🎓';
        case 'update_student':
          return '✏️';
        case 'delete_student':
          return '🗑️';
        case 'add_course':
          return '📚';
        case 'update_course':
          return '✏️';
        case 'delete_course':
          return '🗑️';
        case 'add_grade':
          return '📊';
        case 'update_grade':
          return '✏️';
        case 'delete_grade':
          return '🗑️';
        default:
          return '📋';
      }
    },
    formatTime(timeString) {
      const date = new Date(timeString);
      return date.toLocaleString('zh-CN');
    }
  }
};
</script>

<style scoped>
.home {
  animation: fadeIn 0.6s ease-out;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(20px); }
  to { opacity: 1; transform: translateY(0); }
}

.hero {
  text-align: center;
  padding: 4rem 2rem;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
  border-radius: 12px;
  margin-bottom: 2.5rem;
}

.hero h1 {
  font-size: 2.5rem;
  margin-bottom: 1rem;
  font-weight: 600;
}

.hero p {
  font-size: 1.2rem;
  opacity: 0.9;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 1.5rem;
  margin-bottom: 2.5rem;
}

.stat-card {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  transition: all 0.3s ease;
  display: flex;
  align-items: center;
  gap: 1rem;
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.stat-icon {
  font-size: 2rem;
  width: 60px;
  height: 60px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 50%;
  color: white;
}

.stat-content {
  flex: 1;
}

.stat-content h3 {
  font-size: 0.9rem;
  color: #666;
  margin-bottom: 0.5rem;
  font-weight: 500;
}

.stat-number {
  font-size: 1.8rem;
  font-weight: 600;
  color: #333;
}

.recent-activities {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.recent-activities h2 {
  font-size: 1.3rem;
  margin-bottom: 1.5rem;
  font-weight: 600;
  color: #333;
}

.activity-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.activity-item {
  display: flex;
  align-items: flex-start;
  gap: 1rem;
  padding: 1rem;
  border: 1px solid #eee;
  border-radius: 8px;
  transition: all 0.3s;
}

.activity-item:hover {
  border-color: #667eea;
  box-shadow: 0 2px 8px rgba(102, 126, 234, 0.1);
}

.activity-icon {
  font-size: 1.2rem;
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f0f0f0;
  border-radius: 50%;
  flex-shrink: 0;
}

.activity-content {
  flex: 1;
}

.activity-content p {
  margin-bottom: 0.5rem;
  color: #333;
}

.activity-time {
  font-size: 0.8rem;
  color: #999;
}

@media (max-width: 768px) {
  .hero {
    padding: 2rem 1rem;
  }
  
  .hero h1 {
    font-size: 2rem;
  }
  
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .stat-card {
    padding: 1.5rem;
  }
  
  .recent-activities {
    padding: 1.5rem;
  }
}
</style>