<template>
  <div class="courses">
    <div class="page-header">
      <h1>课程管理</h1>
      <button class="btn primary" @click="goToAddCourse">添加课程</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="courses.length === 0" class="empty">暂无课程</div>
    <div v-else>
      <table class="course-table">
        <thead>
          <tr>
            <th>课程编号</th>
            <th>课程名称</th>
            <th>学分</th>
            <th>学时</th>
            <th>类型</th>
            <th>学期</th>
            <th>院系</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="course in courses" :key="course.id">
            <td>{{ course.courseId }}</td>
            <td>{{ course.name }}</td>
            <td>{{ course.credit }}</td>
            <td>{{ course.hours }}</td>
            <td>{{ course.type }}</td>
            <td>{{ course.semester }}</td>
            <td>{{ course.department?.name || '-' }}</td>
            <td>
              <div class="action-buttons">
                <router-link :to="`/course/${course.id}`" class="btn small">查看</router-link>
                <button class="btn small secondary">编辑</button>
                <button class="btn small danger">删除</button>
              </div>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script>
import { gradeApi } from '../api';

export default {
  name: 'Courses',
  data() {
    return {
      courses: [],
      loading: true,
      error: null
    };
  },
  async mounted() {
    try {
      const response = await gradeApi.getCourses();
      this.courses = response;
    } catch (error) {
      this.error = '获取课程列表失败';
      console.error('Error fetching courses:', error);
    } finally {
      this.loading = false;
    }
  },
  methods: {
    goToAddCourse() {
      this.$router.push('/add-course');
    }
  }
};
</script>

<style scoped>
.courses {
  animation: fadeIn 0.6s ease-out;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(20px); }
  to { opacity: 1; transform: translateY(0); }
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 2rem;
}

.page-header h1 {
  font-size: 2rem;
  font-weight: 600;
  color: #333;
}

.btn {
  padding: 0.8rem 1.5rem;
  border: none;
  border-radius: 6px;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.btn.primary {
  background: #667eea;
  color: white;
}

.btn.primary:hover {
  background: #5a6fe6;
  transform: translateY(-2px);
}

.btn.secondary {
  background: #f0f0f0;
  color: #333;
}

.btn.secondary:hover {
  background: #e0e0e0;
}

.btn.danger {
  background: #e74c3c;
  color: white;
}

.btn.danger:hover {
  background: #c0392b;
}

.btn.small {
  padding: 0.5rem 1rem;
  font-size: 0.85rem;
}

.course-table {
  width: 100%;
  border-collapse: collapse;
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.course-table th,
.course-table td {
  padding: 1rem;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.course-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #333;
}

.course-table tr:hover {
  background: #f5f5f5;
}

.action-buttons {
  display: flex;
  gap: 0.5rem;
}

.loading, .error, .empty {
  text-align: center;
  padding: 3rem;
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.error {
  color: #e74c3c;
}

@media (max-width: 768px) {
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 1rem;
  }
  
  .page-header h1 {
    font-size: 1.5rem;
  }
  
  .course-table {
    font-size: 0.9rem;
  }
  
  .course-table th,
  .course-table td {
    padding: 0.8rem;
  }
}
</style>