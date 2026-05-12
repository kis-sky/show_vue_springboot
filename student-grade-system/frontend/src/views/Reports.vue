<template>
  <div class="reports">
    <h1>统计分析</h1>
    
    <div class="stats-grid">
      <div class="stat-card">
        <h3>平均成绩</h3>
        <p class="stat-value">{{ averageScore.toFixed(2) }}</p>
      </div>
      <div class="stat-card">
        <h3>及格率</h3>
        <p class="stat-value">{{ passRate }}%</p>
      </div>
      <div class="stat-card">
        <h3>优秀率</h3>
        <p class="stat-value">{{ excellentRate }}%</p>
      </div>
      <div class="stat-card">
        <h3>不及格人数</h3>
        <p class="stat-value">{{ failCount }}</p>
      </div>
    </div>
    
    <div class="charts-grid">
      <div class="chart-card">
        <h3>成绩分布</h3>
        <div class="chart-content">
          <div v-for="item in gradeDistribution" :key="item.label" class="chart-item">
            <span class="chart-label">{{ item.label }}</span>
            <div class="chart-bar">
              <div class="chart-fill" :style="{ width: item.percentage + '%' }"></div>
            </div>
            <span class="chart-value">{{ item.count }}人</span>
          </div>
        </div>
      </div>
      
      <div class="chart-card">
        <h3>各院系学生数量</h3>
        <div class="chart-content">
          <div v-for="dept in departmentStats" :key="dept.name" class="chart-item">
            <span class="chart-label">{{ dept.name }}</span>
            <div class="chart-bar">
              <div class="chart-fill dept" :style="{ width: dept.percentage + '%' }"></div>
            </div>
            <span class="chart-value">{{ dept.count }}人</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { gradeApi } from '../api';

export default {
  name: 'Reports',
  data() {
    return {
      grades: [],
      students: [],
      departments: [],
      loading: true,
      error: null
    };
  },
  computed: {
    averageScore() {
      if (this.grades.length === 0) return 0;
      const total = this.grades.reduce((sum, g) => sum + (g.score || 0), 0);
      return total / this.grades.length;
    },
    passRate() {
      if (this.grades.length === 0) return 0;
      const passCount = this.grades.filter(g => g.score >= 60).length;
      return Math.round((passCount / this.grades.length) * 100);
    },
    excellentRate() {
      if (this.grades.length === 0) return 0;
      const excellentCount = this.grades.filter(g => g.score >= 90).length;
      return Math.round((excellentCount / this.grades.length) * 100);
    },
    failCount() {
      return this.grades.filter(g => g.score < 60).length;
    },
    gradeDistribution() {
      const dist = [
        { label: '90-100', min: 90, max: 100, count: 0 },
        { label: '80-89', min: 80, max: 89, count: 0 },
        { label: '70-79', min: 70, max: 79, count: 0 },
        { label: '60-69', min: 60, max: 69, count: 0 },
        { label: '0-59', min: 0, max: 59, count: 0 }
      ];
      
      this.grades.forEach(g => {
        if (g.score >= 90 && g.score <= 100) dist[0].count++;
        else if (g.score >= 80 && g.score <= 89) dist[1].count++;
        else if (g.score >= 70 && g.score <= 79) dist[2].count++;
        else if (g.score >= 60 && g.score <= 69) dist[3].count++;
        else if (g.score < 60) dist[4].count++;
      });
      
      const maxCount = Math.max(...dist.map(d => d.count), 1);
      return dist.map(d => ({
        ...d,
        percentage: (d.count / maxCount) * 100
      }));
    },
    departmentStats() {
      // 计算每个院系的学生数量
      const deptCounts = {};
      this.students.forEach(student => {
        if (student.department) {
          const deptId = student.department.id;
          deptCounts[deptId] = (deptCounts[deptId] || 0) + 1;
        }
      });
      
      // 构建院系统计数据
      const stats = this.departments.map(dept => ({
        name: dept.name,
        count: deptCounts[dept.id] || 0
      }));
      
      const maxCount = Math.max(...stats.map(s => s.count), 1);
      return stats.map(s => ({
        ...s,
        percentage: (s.count / maxCount) * 100
      }));
    }
  },
  async mounted() {
    try {
      const [gradesRes, studentsRes, deptsRes] = await Promise.all([
        gradeApi.getGrades(),
        gradeApi.getStudents(),
        gradeApi.getDepartments()
      ]);
      
      this.grades = gradesRes;
      this.students = studentsRes;
      this.departments = deptsRes;
    } catch (error) {
      this.error = '获取统计数据失败';
      console.error('Error fetching stats:', error);
    } finally {
      this.loading = false;
    }
  }
};
</script>

<style scoped>
.reports {
  animation: fadeIn 0.6s ease-out;
}

@keyframes fadeIn {
  from { opacity: 0; transform: translateY(20px); }
  to { opacity: 1; transform: translateY(0); }
}

.reports h1 {
  font-size: 2rem;
  font-weight: 600;
  color: #333;
  margin-bottom: 2rem;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 1.5rem;
  margin-bottom: 2.5rem;
}

.stat-card {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
  text-align: center;
  transition: all 0.3s ease;
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.stat-card h3 {
  font-size: 0.9rem;
  color: #666;
  margin-bottom: 1rem;
  font-weight: 500;
}

.stat-value {
  font-size: 2rem;
  font-weight: 600;
  color: #667eea;
}

.charts-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(400px, 1fr));
  gap: 1.5rem;
}

.chart-card {
  background: white;
  padding: 2rem;
  border-radius: 12px;
  box-shadow: 0 4px 12px rgba(0,0,0,0.1);
}

.chart-card h3 {
  font-size: 1.2rem;
  margin-bottom: 1.5rem;
  font-weight: 600;
  color: #333;
}

.chart-content {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.chart-item {
  display: flex;
  align-items: center;
  gap: 1rem;
}

.chart-label {
  width: 80px;
  font-size: 0.9rem;
  color: #666;
}

.chart-bar {
  flex: 1;
  height: 24px;
  background: #f0f0f0;
  border-radius: 12px;
  overflow: hidden;
}

.chart-fill {
  height: 100%;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  border-radius: 12px;
  transition: width 0.5s ease;
}

.chart-fill.dept {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.chart-value {
  width: 60px;
  font-size: 0.9rem;
  color: #666;
  text-align: right;
}

.loading, .error {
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
  .reports h1 {
    font-size: 1.5rem;
  }
  
  .stats-grid {
    grid-template-columns: repeat(2, 1fr);
  }
  
  .stat-card {
    padding: 1.5rem;
  }
  
  .stat-value {
    font-size: 1.5rem;
  }
  
  .charts-grid {
    grid-template-columns: 1fr;
  }
  
  .chart-card {
    padding: 1.5rem;
  }
}
</style>