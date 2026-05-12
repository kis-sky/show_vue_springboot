<template>
  <div class="students">
    <div class="page-header">
      <h1>学生管理</h1>
      <button class="btn primary" @click="goToAddStudent">添加学生</button>
    </div>
    
    <div class="search-bar">
      <input type="text" v-model="searchKeyword" placeholder="搜索学生姓名或学号" class="search-input">
      <button class="btn" @click="searchStudents">搜索</button>
    </div>
    
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="students.length === 0" class="empty">暂无学生</div>
    <div v-else>
      <table class="student-table">
        <thead>
          <tr>
            <th>学号</th>
            <th>姓名</th>
            <th>性别</th>
            <th>院系</th>
            <th>专业</th>
            <th>班级</th>
            <th>入学年份</th>
            <th>操作</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="student in students" :key="student.id">
            <td>{{ student.studentId }}</td>
            <td>{{ student.name }}</td>
            <td>{{ student.gender }}</td>
            <td>{{ student.department?.name || '-' }}</td>
            <td>{{ student.major }}</td>
            <td>{{ student.classNumber }}</td>
            <td>{{ student.admissionYear }}</td>
            <td>
              <div class="action-buttons">
                <router-link :to="`/student/${student.id}`" class="btn small">查看</router-link>
                <button class="btn small secondary">编辑</button>
                <button class="btn small danger" @click="deleteStudent(student.id)">删除</button>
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
  name: 'Students',
  data() {
    return {
      students: [],
      loading: true,
      error: null,
      searchKeyword: ''
    };
  },
  async mounted() {
    await this.loadStudents();
  },
  methods: {
    async loadStudents() {
      try {
        const response = await gradeApi.getStudents();
        this.students = response;
      } catch (error) {
        this.error = '获取学生列表失败';
        console.error('Error fetching students:', error);
      } finally {
        this.loading = false;
      }
    },
    async searchStudents() {
      if (this.searchKeyword) {
        try {
          const response = await gradeApi.searchStudents(this.searchKeyword);
          this.students = response;
        } catch (error) {
          this.error = '搜索失败';
          console.error('Error searching students:', error);
        }
      } else {
        await this.loadStudents();
      }
    },
    async deleteStudent(id) {
      if (confirm('确定要删除这个学生吗？')) {
        try {
          await gradeApi.deleteStudent(id);
          await this.loadStudents();
        } catch (error) {
          alert('删除失败');
          console.error('Error deleting student:', error);
        }
      }
    },
    goToAddStudent() {
      this.$router.push('/add-student');
    }
  }
};
</script>

<style scoped>
.students {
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

.search-bar {
  display: flex;
  gap: 1rem;
  margin-bottom: 2rem;
}

.search-input {
  flex: 1;
  padding: 0.8rem;
  border: 1px solid #ddd;
  border-radius: 6px;
  font-size: 1rem;
  transition: border-color 0.3s;
}

.search-input:focus {
  outline: none;
  border-color: #667eea;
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

.student-table {
  width: 100%;
  border-collapse: collapse;
  background: white;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.student-table th,
.student-table td {
  padding: 1rem;
  text-align: left;
  border-bottom: 1px solid #eee;
}

.student-table th {
  background: #f8f9fa;
  font-weight: 600;
  color: #333;
}

.student-table tr:hover {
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
  
  .search-bar {
    flex-direction: column;
  }
  
  .student-table {
    font-size: 0.9rem;
  }
  
  .student-table th,
  .student-table td {
    padding: 0.8rem;
  }
  
  .action-buttons {
    flex-direction: column;
  }
}
</style>