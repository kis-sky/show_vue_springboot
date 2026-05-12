<template>
  <div class="student-detail">
    <div class="page-header">
      <h1>学生详情</h1>
      <button class="btn primary">编辑</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="!student" class="not-found">学生不存在</div>
    <div v-else>
      <div class="student-info">
        <div class="info-card">
          <h2>{{ student.name }} ({{ student.studentId }})</h2>
          <div class="info-grid">
            <div class="info-item">
              <label>性别</label>
              <span>{{ student.gender }}</span>
            </div>
            <div class="info-item">
              <label>出生日期</label>
              <span>{{ student.birthDate }}</span>
            </div>
            <div class="info-item">
              <label>联系电话</label>
              <span>{{ student.phone }}</span>
            </div>
            <div class="info-item">
              <label>邮箱</label>
              <span>{{ student.email }}</span>
            </div>
            <div class="info-item">
              <label>院系</label>
              <span>{{ student.department?.name || '-' }}</span>
            </div>
            <div class="info-item">
              <label>专业</label>
              <span>{{ student.major }}</span>
            </div>
            <div class="info-item">
              <label>班级</label>
              <span>{{ student.classNumber }}</span>
            </div>
            <div class="info-item">
              <label>入学年份</label>
              <span>{{ student.admissionYear }}</span>
            </div>
          </div>
        </div>
      </div>
      
      <div class="grades-section">
        <h2>成绩记录</h2>
        <div class="grade-stats">
          <div class="stat-item">
            <span class="stat-label">平均成绩</span>
            <span class="stat-value">{{ averageScore.toFixed(2) }}</span>
          </div>
          <div class="stat-item">
            <span class="stat-label">课程总数</span>
            <span class="stat-value">{{ grades.length }}</span>
          </div>
          <div class="stat-item">
            <span class="stat-label">及格率</span>
            <span class="stat-value">{{ passRate }}%</span>
          </div>
        </div>
        
        <table class="grade-table">
          <thead>
            <tr>
              <th>课程名称</th>
              <th>学分</th>
              <th>成绩</th>
              <th>等级</th>
              <th>学期</th>
              <th>学年</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="grade in grades" :key="grade.id">
              <td>{{ grade.course?.name || '-' }}</td>
              <td>{{ grade.course?.credit || '-' }}</td>
              <td>{{ grade.score }}</td>
              <td>{{ grade.gradeLevel }}</td>
              <td>{{ grade.semester }}</td>
              <td>{{ grade.year }}</td>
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
  name: 'StudentDetail',
  data() {
    return {
      student: null,
      grades: [],
      averageScore: 0,
      passRate: 0,
      loading: true,
      error: null
    };
  },
  async mounted() {
    const studentId = this.$route.params.id;
    try {
      // 获取学生信息
      const studentResponse = await gradeApi.getStudentById(studentId);
      this.student = studentResponse;
      
      // 获取学生成绩
      const gradesResponse = await gradeApi.getGradesByStudent(studentId);
      this.grades = gradesResponse;
      
      // 计算统计数据
      if (this.grades.length > 0) {
        const totalScore = this.grades.reduce((sum, grade) => sum + grade.score, 0);
        this.averageScore = totalScore / this.grades.length;
        
        const passCount = this.grades.filter(grade => grade.score >= 60).length;
        this.passRate = Math.round((passCount / this.grades.length) * 100);
      }
    } catch (error) {
      this.error = '获取学生信息失败';
      console.error('Error fetching student details:', error);
    } finally {
      this.loading = false;
    }
  }
};
</script>

<style scoped>
.student-detail {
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

.student-info {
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

.grade-stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  gap: 1rem;
  margin-bottom: 2rem;
  padding: 1.5rem;
  background: #f8f9fa;
  border-radius: 8px;
}

.stat-item {
  text-align: center;
}

.stat-label {
  display: block;
  font-size: 0.9rem;
  color: #666;
  margin-bottom: 0.5rem;
}

.stat-value {
  display: block;
  font-size: 1.5rem;
  font-weight: 600;
  color: #667eea;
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
  
  .grade-stats {
    grid-template-columns: repeat(3, 1fr);
  }
  
  .grade-table {
    font-size: 0.9rem;
  }
  
  .grade-table th,
  .grade-table td {
    padding: 0.8rem;
  }
}
</style>