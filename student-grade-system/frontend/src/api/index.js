const API_BASE_URL = '';

const apiRequest = async (url, options = {}) => {
  try {
    const response = await fetch(`${API_BASE_URL}${url}`, {
      ...options,
      headers: {
        'Content-Type': 'application/json',
        ...options.headers
      }
    });

    if (!response.ok) {
      throw new Error(`HTTP error! status: ${response.status}`);
    }

    return await response.json();
  } catch (error) {
    console.error('API request error:', error);
    throw error;
  }
};

export const gradeApi = {
  // 学生相关
  getStudents: () => apiRequest('/api/students'),
  getStudentById: (id) => apiRequest(`/api/students/${id}`),
  getStudentByStudentId: (studentId) => apiRequest(`/api/students/studentId/${studentId}`),
  createStudent: (student) => apiRequest('/api/students', {
    method: 'POST',
    body: JSON.stringify(student)
  }),
  updateStudent: (id, student) => apiRequest(`/api/students/${id}`, {
    method: 'PUT',
    body: JSON.stringify(student)
  }),
  deleteStudent: (id) => apiRequest(`/api/students/${id}`, {
    method: 'DELETE'
  }),
  getStudentsByDepartment: (departmentId) => apiRequest(`/api/students/department/${departmentId}`),
  getStudentsByClass: (classNumber) => apiRequest(`/api/students/class/${classNumber}`),
  searchStudents: (keyword) => apiRequest(`/api/students/search?keyword=${encodeURIComponent(keyword)}`),

  // 院系相关
  getDepartments: () => apiRequest('/api/departments'),
  getEnabledDepartments: () => apiRequest('/api/departments/enabled'),
  getDepartmentById: (id) => apiRequest(`/api/departments/${id}`),
  getDepartmentByCode: (code) => apiRequest(`/api/departments/code/${code}`),
  createDepartment: (department) => apiRequest('/api/departments', {
    method: 'POST',
    body: JSON.stringify(department)
  }),
  updateDepartment: (id, department) => apiRequest(`/api/departments/${id}`, {
    method: 'PUT',
    body: JSON.stringify(department)
  }),
  deleteDepartment: (id) => apiRequest(`/api/departments/${id}`, {
    method: 'DELETE'
  }),

  // 课程相关
  getCourses: () => apiRequest('/api/courses'),
  getCourseById: (id) => apiRequest(`/api/courses/${id}`),
  getCourseByCourseId: (courseId) => apiRequest(`/api/courses/courseId/${courseId}`),
  createCourse: (course) => apiRequest('/api/courses', {
    method: 'POST',
    body: JSON.stringify(course)
  }),
  updateCourse: (id, course) => apiRequest(`/api/courses/${id}`, {
    method: 'PUT',
    body: JSON.stringify(course)
  }),
  deleteCourse: (id) => apiRequest(`/api/courses/${id}`, {
    method: 'DELETE'
  }),
  getCoursesByDepartment: (departmentId) => apiRequest(`/api/courses/department/${departmentId}`),
  getCoursesBySemester: (semester) => apiRequest(`/api/courses/semester/${semester}`),
  getCoursesByType: (type) => apiRequest(`/api/courses/type/${type}`),

  // 成绩相关
  getGrades: () => apiRequest('/api/grades'),
  getGradeById: (id) => apiRequest(`/api/grades/${id}`),
  getGradesByStudent: (studentId) => apiRequest(`/api/grades/student/${studentId}`),
  getGradesByCourse: (courseId) => apiRequest(`/api/grades/course/${courseId}`),
  createGrade: (grade) => apiRequest('/api/grades', {
    method: 'POST',
    body: JSON.stringify(grade)
  }),
  updateGrade: (id, grade) => apiRequest(`/api/grades/${id}`, {
    method: 'PUT',
    body: JSON.stringify(grade)
  }),
  deleteGrade: (id) => apiRequest(`/api/grades/${id}`, {
    method: 'DELETE'
  }),
  getGradeByStudentAndCourse: (studentId, courseId) => apiRequest(`/api/grades/student-course/${studentId}/${courseId}`),
  getAverageScoreByStudent: (studentId) => apiRequest(`/api/grades/average/${studentId}`),
  getGradesBySemester: (semester) => apiRequest(`/api/grades/semester/${semester}`),
  getGradesByYear: (year) => apiRequest(`/api/grades/year/${year}`),
  
  // 活动相关
  getRecentActivities: () => apiRequest('/api/activities/recent')
};