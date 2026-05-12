<template>
  <div class="department-detail">
    <div class="page-header">
      <h1>院系详情</h1>
      <button class="btn primary">编辑</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="!department" class="not-found">院系不存在</div>
    <div v-else>
      <div class="department-info">
        <div class="info-card">
          <div class="info-grid">
            <div class="info-item">
              <label>院系名称</label>
              <span>{{ department.name }}</span>
            </div>
            <div class="info-item">
              <label>院系编码</label>
              <span>{{ department.code }}</span>
            </div>
            <div class="info-item">
              <label>状态</label>
              <span :class="['status-badge', department.enabled ? 'enabled' : 'disabled']">
                {{ department.enabled ? '启用' : '禁用' }}
              </span>
            </div>
            <div class="info-item">
              <label>学生数量</label>
              <span>{{ department.students?.length || 0 }}</span>
            </div>
            <div class="info-item">
              <label>课程数量</label>
              <span>{{ department.courses?.length || 0 }}</span>
            </div>
            <div class="info-item full-width">
              <label>描述</label>
              <span>{{ department.description || '-' }}</span>
            </div>
          </div>
        </div>
      </div>
      
      <div class="related-section">
        <h2>院系学生</h2>
        <table class="student-table">
          <thead>
            <tr>
              <th>学号</th>
              <th>姓名</th>
              <th>专业</th>
              <th>班级</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="student in department.students" :key="student.id">
              <td>{{ student.studentId }}</td>
              <td>{{ student.name }}</td>
              <td>{{ student.major }}</td>
              <td>{{ student.classNumber }}</td>
            </tr>
          </tbody>
        </table>
      </div>
      
      <div class="related-section">
        <h2>开设课程</h2>
        <table class="course-table">
          <thead>
            <tr>
              <th>课程编号</th>
              <th>课程名称</th>
              <th>学分</th>
              <th>类型</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="course in department.courses" :key="course.id">
              <td>{{ course.courseId }}</td>
              <td>{{ course.name }}</td>
              <td>{{ course.credit }}</td>
              <td>{{ course.type }}</td>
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
  name: 'DepartmentDetail',
  data() {
    return {
      department: null,
      loading: true,
      error: null
    };
  },
  async mounted() {
    const deptId = this.$route.params.id;
    try {
      const response = await gradeApi.getDepartmentById(deptId);
      this.department = response;
    } catch (error) {
      this.error = '获取院系信息失败';
      console.error('Error fetching department details:', error);
    } finally {
      this.loading = false;
    }
  }
};
</script>

<style scoped>
.department-detail {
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

.department-info {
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

.status-badge {
  padding: 0.3rem 0.8rem;
  border-radius: 20px;
  font-size: 0.8rem;
  font-weight: 500;
  display: inline-block;
  width: fit-content;
}

.status-badge.enabled {
  background: #d4edda;
  color: #155724;
}

.status-badge.disabled {
  background: #f8d7da;
  color: #721c24;
}

.related-section {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  margin-bottom: 1.5rem;
}

.related-section h2 {
  font-size: 1.3rem;
  margin-bottom: 1.5rem;
  font-weight: 600;
  color: #333;
}

.student-table,
.course-table {
  width: 100%;
  border-collapse: collapse;
}

.student-table th,
.student-table td,
.course-table th,
.course-table td {
  padding: 1rem;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.student-table th,
.course-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #333;
}

.student-table tr:hover,
.course-table tr:hover {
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
  .related-section {
    padding: 1.5rem;
  }
  
  .info-grid {
    grid-template-columns: 1fr;
  }
}
</style>