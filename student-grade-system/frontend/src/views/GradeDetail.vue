<template>
  <div class="grade-detail">
    <div class="page-header">
      <h1>成绩详情</h1>
      <button class="btn primary">编辑</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="!grade" class="not-found">成绩记录不存在</div>
    <div v-else>
      <div class="grade-info">
        <div class="info-card">
          <div class="info-grid">
            <div class="info-item">
              <label>学生姓名</label>
              <span>{{ grade.student?.name || '-' }}</span>
            </div>
            <div class="info-item">
              <label>学号</label>
              <span>{{ grade.student?.studentId || '-' }}</span>
            </div>
            <div class="info-item">
              <label>课程名称</label>
              <span>{{ grade.course?.name || '-' }}</span>
            </div>
            <div class="info-item">
              <label>课程编号</label>
              <span>{{ grade.course?.courseId || '-' }}</span>
            </div>
            <div class="info-item">
              <label>成绩</label>
              <span :class="getScoreClass(grade.score)">{{ grade.score }}</span>
            </div>
            <div class="info-item">
              <label>等级</label>
              <span>{{ grade.gradeLevel }}</span>
            </div>
            <div class="info-item">
              <label>学期</label>
              <span>{{ grade.semester }}</span>
            </div>
            <div class="info-item">
              <label>学年</label>
              <span>{{ grade.year }}</span>
            </div>
            <div class="info-item full-width">
              <label>备注</label>
              <span>{{ grade.remark || '-' }}</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { gradeApi } from '../api';

export default {
  name: 'GradeDetail',
  data() {
    return {
      grade: null,
      loading: true,
      error: null
    };
  },
  async mounted() {
    const gradeId = this.$route.params.id;
    try {
      const response = await gradeApi.getGradeById(gradeId);
      this.grade = response;
    } catch (error) {
      this.error = '获取成绩详情失败';
      console.error('Error fetching grade details:', error);
    } finally {
      this.loading = false;
    }
  },
  methods: {
    getScoreClass(score) {
      if (!score) return '';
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
.grade-detail {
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

.grade-info {
  margin-bottom: 2.5rem;
}

.info-card {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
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

.info-item.full-width {
  grid-column: 1 / -1;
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

.score {
  padding: 0.3rem 0.8rem;
  border-radius: 20px;
  font-weight: 600;
  display: inline-block;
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
  
  .info-card {
    padding: 1.5rem;
  }
  
  .info-grid {
    grid-template-columns: 1fr;
  }
}
</style>