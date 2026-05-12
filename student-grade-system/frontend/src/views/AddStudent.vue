<template>
  <div class="add-student">
    <div class="page-header">
      <h1>添加学生</h1>
      <router-link to="/students" class="btn secondary">返回</router-link>
    </div>
    
    <div class="form-container">
      <form @submit.prevent="addStudent">
        <div class="form-row">
          <div class="form-group">
            <label for="studentId">学号</label>
            <input type="text" id="studentId" v-model="formData.studentId" required>
          </div>
          <div class="form-group">
            <label for="name">姓名</label>
            <input type="text" id="name" v-model="formData.name" required>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group">
            <label for="gender">性别</label>
            <select id="gender" v-model="formData.gender" required>
              <option value="">请选择</option>
              <option value="男">男</option>
              <option value="女">女</option>
            </select>
          </div>
          <div class="form-group">
            <label for="birthDate">出生日期</label>
            <input type="date" id="birthDate" v-model="formData.birthDate" required>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group">
            <label for="phone">电话</label>
            <input type="text" id="phone" v-model="formData.phone" required>
          </div>
          <div class="form-group">
            <label for="email">邮箱</label>
            <input type="email" id="email" v-model="formData.email" required>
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
            <label for="major">专业</label>
            <input type="text" id="major" v-model="formData.major" required>
          </div>
        </div>
        
        <div class="form-row">
          <div class="form-group">
            <label for="classNumber">班级</label>
            <input type="text" id="classNumber" v-model="formData.classNumber" required>
          </div>
          <div class="form-group">
            <label for="admissionYear">入学年份</label>
            <input type="text" id="admissionYear" v-model="formData.admissionYear" required>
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
  name: 'AddStudent',
  data() {
    return {
      formData: {
        studentId: '',
        name: '',
        gender: '',
        birthDate: '',
        phone: '',
        email: '',
        departmentId: '',
        major: '',
        classNumber: '',
        admissionYear: ''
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
    async addStudent() {
      try {
        this.loading = true;
        const student = {
          ...this.formData,
          department: this.formData.departmentId ? { id: this.formData.departmentId } : null,
          enabled: true
        };
        await gradeApi.createStudent(student);
        this.$router.push('/students');
      } catch (error) {
        this.error = '添加学生失败';
        console.error('Error adding student:', error);
      } finally {
        this.loading = false;
      }
    }
  }
};
</script>

<style scoped>
.add-student {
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
.form-group select {
  width: 100%;
  padding: 0.8rem;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.form-group input:focus,
.form-group select:focus {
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