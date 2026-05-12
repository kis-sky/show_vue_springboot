<template>
  <div class="add-course">
    <div class="page-header">
      <h1>添加课程</h1>
      <router-link to="/courses" class="btn secondary">返回</router-link>
    </div>
    
    <div class="form-container">
      <form @submit.prevent="addCourse">
        <div class="form-row">
          <div class="form-group">
            <label for="courseId">课程编号</label>
            <input type="text" id="courseId" v-model="formData.courseId" required>
          </div>
          <div class="form-group">
            <label for="name">课程名称</label>
            <input type="text" id="name" v-model="formData.name" required>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group">
            <label for="departmentId">院系</label>
            <select id="departmentId" v-model="formData.departmentId" required>
              <option value="">请选择</option>
              <option v-for="dept in departments" :key="dept.id" :value="dept.id">{{ dept.name }}</option>
            </select>
          </div>
          <div class="form-group">
            <label for="credit">学分</label>
            <input type="number" id="credit" v-model.number="formData.credit" required>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group">
            <label for="hours">学时</label>
            <input type="number" id="hours" v-model.number="formData.hours" required>
          </div>
          <div class="form-group">
            <label for="type">类型</label>
            <select id="type" v-model="formData.type" required>
              <option value="">请选择</option>
              <option value="必修课">必修课</option>
              <option value="选修课">选修课</option>
              <option value="通识课">通识课</option>
            </select>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group">
            <label for="semester">学期</label>
            <input type="text" id="semester" v-model="formData.semester" required>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group">
            <label for="description">课程描述</label>
            <textarea id="description" v-model="formData.description" rows="3"></textarea>
          </div>
        </div>
        
        <div class="form-actions">
          <button type="submit" class="btn primary" :disabled="loading">
            {{ loading ? '提交中...' : '提交' }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script>
import { gradeApi } from '../api';

export default {
  name: 'AddCourse',
  data() {
    return {
      formData: {
        courseId: '',
        name: '',
        description: '',
        departmentId: '',
        credit: 0,
        hours: 0,
        type: '',
        semester: ''
      },
      departments: [],
      loading: false,
      error: null
    };
  },
  async mounted() {
    await this.loadDepartments();
  },
  methods: {
    async loadDepartments() {
      try {
        const response = await gradeApi.getDepartments();
        this.departments = response;
      } catch (error) {
        this.error = '获取院系列表失败';
        console.error('Error fetching departments:', error);
      }
    },
    async addCourse() {
      try {
        this.loading = true;
        const course = {
          ...this.formData,
          department: this.formData.departmentId ? { id: this.formData.departmentId } : null,
          enabled: true
        };
        await gradeApi.createCourse(course);
        this.$router.push('/courses');
      } catch (error) {
        this.error = '添加课程失败';
        console.error('Error adding course:', error);
      } finally {
        this.loading = false;
      }
    }
  }
};
</script>

<style scoped>
.add-course {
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

.form-container {
  background: white;
  border-radius: 12px;
  padding: 2rem;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.form-row {
  display: flex;
  gap: 2rem;
  margin-bottom: 1.5rem;
}

.form-group {
  flex: 1;
}

.form-group label {
  display: block;
  margin-bottom: 0.5rem;
  font-weight: 500;
  color: #333;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 0.8rem;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.form-group input:focus,
.form-group select:focus,
.form-group textarea:focus {
  outline: none;
  border-color: #667eea;
}

.form-actions {
  display: flex;
  justify-content: flex-end;
  margin-top: 2rem;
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

.btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
  transform: none;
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
  
  .form-row {
    flex-direction: column;
    gap: 1rem;
  }
  
  .form-container {
    padding: 1.5rem;
  }
}
</style>