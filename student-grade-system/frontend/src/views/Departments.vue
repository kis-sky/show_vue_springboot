<template>
  <div class="departments">
    <div class="page-header">
      <h1>院系管理</h1>
      <button class="btn primary">添加院系</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="departments.length === 0" class="empty">暂无院系</div>
    <div v-else>
      <div class="department-grid">
        <div v-for="dept in departments" :key="dept.id" class="department-card">
          <div class="dept-header">
            <h3>{{ dept.name }}</h3>
            <span :class="['status-badge', dept.enabled ? 'enabled' : 'disabled']">
              {{ dept.enabled ? '启用' : '禁用' }}
            </span>
          </div>
          <p class="dept-code">编码: {{ dept.code }}</p>
          <p class="dept-desc">{{ dept.description || '暂无描述' }}</p>
          <div class="dept-stats">
            <span>学生: {{ dept.studentCount || 0 }}</span>
            <span>课程: {{ dept.courseCount || 0 }}</span>
          </div>
          <div class="dept-actions">
            <router-link :to="`/department/${dept.id}`" class="btn small">查看</router-link>
            <button class="btn small secondary">编辑</button>
            <button class="btn small danger">删除</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { gradeApi } from '../api';

export default {
  name: 'Departments',
  data() {
    return {
      departments: [],
      loading: true,
      error: null
    };
  },
  async mounted() {
    try {
      const response = await gradeApi.getDepartments();
      this.departments = response;
    } catch (error) {
      this.error = '获取院系列表失败';
      console.error('Error fetching departments:', error);
    } finally {
      this.loading = false;
    }
  }
};
</script>

<style scoped>
.departments {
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

.department-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 1.5rem;
}

.department-card {
  background: white;
  padding: 1.5rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  transition: all 0.3s ease;
}

.department-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.dept-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
}

.dept-header h3 {
  font-size: 1.2rem;
  font-weight: 600;
  color: #333;
}

.status-badge {
  padding: 0.3rem 0.8rem;
  border-radius: 20px;
  font-size: 0.8rem;
  font-weight: 500;
}

.status-badge.enabled {
  background: #d4edda;
  color: #155724;
}

.status-badge.disabled {
  background: #f8d7da;
  color: #721c24;
}

.dept-code {
  font-size: 0.9rem;
  color: #666;
  margin-bottom: 0.5rem;
}

.dept-desc {
  font-size: 0.95rem;
  color: #555;
  margin-bottom: 1rem;
  line-height: 1.5;
}

.dept-stats {
  display: flex;
  gap: 1.5rem;
  margin-bottom: 1rem;
  font-size: 0.9rem;
  color: #666;
}

.dept-actions {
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
  
  .department-grid {
    grid-template-columns: 1fr;
  }
}
</style>