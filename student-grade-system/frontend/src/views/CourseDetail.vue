<template>
  <div class="course-detail">
    <div class="page-header">
      <h1>课程详情</h1>
      <button class="btn primary">编辑</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="!course" class="not-found">课程不存在</div>
    <div v-else>
      <div class="course-info">
        <div class="info-card">
          <h2>{{ course.name }} ({{ course.courseId }})</h2>
          <div class="info-grid">
            <div class="info-item">
              <label>学分</label>
              <span>{{ course.credit }}</span>
            </div>
            <div class="info-item">
              <label>学时</label>
              <span>{{ course.hours }}</span>
            </div>
            <div class="info-item">
              <label>类型</label>
              <span>{{ course.type }}</span>
            </div>
            <div class="info-item">
              <label>学期</label>
              <span>{{ course.semester }}</span>
            </div>
            <div class="info-item">
              <label>院系</label>
              <span>{{ course.department?.name || '-' }}</span>
            </div>
            <div class="info-item">
              <label>描述</label>
              <span>{{ course.description || '-' }}</span>
            </div>
          </div>
        </div>
      </div>
      
      <div class="grades-section">
        <h2>选修学生 ({{ grades.length }})</h2>
        <table class="grade-table">
          <thead>
            <tr>
              <th>学号</th>
              <th>姓名</th>
              <th>成绩</th>
              <th>等级</th>
              <th>学期</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="grade in grades" :key="grade.id">
              <td>{{ grade.student?.studentId || '-' }}</td>
              <td>{{ grade.student?.name || '-' }}</td>
              <td>{{ grade.score || '-' }}</td>
              <td>{{ grade.gradeLevel || '-' }}</td>
              <td>{{ grade.semester }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </div>
  </div>
</template>

<script>
import { gradeApi } from '../api';

export default {
  name: 'CourseDetail',
  data() {
    return {
      course: null,
      grades: [],
      loading: true,
      error: null
    };
  },
  async mounted() {
    const courseId = this.$route.params.id;
    try {
      const courseResponse = await gradeApi.getCourseById(courseId);
      this.course = courseResponse;
      
      const gradesResponse = await gradeApi.getGradesByCourse(courseId);
      this.grades = gradesResponse;
    } catch (error) {
      this.error = '获取课程信息失败';
      console.error('Error fetching course details:', error);
    } finally {
      this.loading = false;
    }
  }
};
</script>

<style scoped>
.course-detail {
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

.course-info {
  margin-bottom: 2.5rem;
}

.info-card {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.info-card h2 {
  font-size: 1.5rem;
  margin-bottom: 2rem;
  font-weight: 600;
  color: #333;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 1.5rem;
}

.info-item {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

.info-item label {
  font-size: 0.9rem;
  color: #666;
  font-weight: 500;
}

.info-item span {
  font-size: 1rem;
  color: #333;
}

.grades-section {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.grades-section h2 {
  font-size: 1.3rem;
  margin-bottom: 1.5rem;
  font-weight: 600;
  color: #333;
}

.grade-table {
  width: 100%;
  border-collapse: collapse;
}

.grade-table th,
.grade-table td {
  padding: 1rem;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.grade-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #333;
}

.grade-table tr:hover {
  background: #f5f5f5;
}

.loading, .error, .not-found {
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
  
  .info-card,
  .grades-section {
    padding: 1.5rem;
  }
  
  .info-grid {
    grid-template-columns: 1fr;
  }
}
</style>