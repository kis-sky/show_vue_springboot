<template>
  <div class="grades">
    <div class="page-header">
      <h1>成绩管理</h1>
      <button class="btn primary">添加成绩</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="grades.length === 0" class="empty">暂无成绩记录</div>
    <div v-else>
      <table class="grade-table">
        <thead>
          <tr>
            <th>学号</th>
            <th>学生姓名</th>
            <th>课程名称</th>
            <th>成绩</th>
            <th>等级</th>
            <th>学期</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="grade in grades" :key="grade.id">
            <td>{{ grade.student?.studentId || '-' }}</td>
            <td>{{ grade.student?.name || '-' }}</td>
            <td>{{ grade.course?.name || '-' }}</td>
            <td>
              <span :class="getScoreClass(grade.score)">{{ grade.score }}</span>
            </td>
            <td>{{ grade.gradeLevel }}</td>
            <td>{{ grade.semester }} - {{ grade.year }}</td>
            <td>
              <div class="action-buttons">
                <router-link :to="`/grade/${grade.id}`" class="btn small">查看</router-link>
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
  name: 'Grades',
  data() {
    return {
      grades: [],
      loading: true,
      error: null
    };
  },
  async mounted() {
    try {
      const response = await gradeApi.getGrades();
      this.grades = response;
    } catch (error) {
      this.error = '获取成绩列表失败';
      console.error('Error fetching grades:', error);
    } finally {
      this.loading = false;
    }
  },
  methods: {
    getScoreClass(score) {
      if (score >= 90) return 'score excellent';
      if (score >= 80) return 'score good';
      if (score >= 70) return 'score medium';
      if (score >= 60) return 'score pass';
      return 'score fail';
    }
  }
};
</script>

<style scoped>
.grades {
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

.grade-table {
  width: 100%;
  border-collapse: collapse;
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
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

.score {
  padding: 0.3rem 0.8rem;
  border-radius: 20px;
  font-weight: 600;
}

.score.excellent {
  background: #d4edda;
  color: #155724;
}

.score.good {
  background: #cce5ff;
  color: #004085;
}

.score.medium {
  background: #fff3cd;
  color: #856404;
}

.score.pass {
  background: #ffeaa7;
  color: #806500;
}

.score.fail {
  background: #f8d7da;
  color: #721c24;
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
  
  .grade-table {
    font-size: 0.9rem;
  }
  
  .grade-table th,
  .grade-table td {
    padding: 0.8rem;
  }
}
</style>