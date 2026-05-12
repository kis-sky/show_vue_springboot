package com.student;

import com.student.entity.Department;
import com.student.entity.Student;
import com.student.entity.Course;
import com.student.entity.Grade;
import com.student.repository.DepartmentRepository;
import com.student.repository.StudentRepository;
import com.student.repository.CourseRepository;
import com.student.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class DataInitializer implements ApplicationRunner {
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Autowired
    private StudentRepository studentRepository;
    
    @Autowired
    private CourseRepository courseRepository;
    
    @Autowired
    private GradeRepository gradeRepository;
    
    private Random random = new Random();
    
    // 常见的中文姓氏
    private String[] surnames = {
        "王", "李", "张", "刘", "陈", "杨", "赵", "黄", "周", "吴",
        "徐", "孙", "马", "朱", "胡", "郭", "何", "高", "林", "罗",
        "郑", "梁", "谢", "宋", "唐", "许", "韩", "冯", "邓", "曹"
    };
    
    // 常见的中文名字
    private String[] names = {
        "伟", "芳", "娜", "敏", "静", "丽", "强", "磊", "军", "洋",
        "勇", "艳", "杰", "娟", "涛", "明", "超", "秀英", "霞", "平",
        "刚", "桂英", "燕", "红", "云", "飞", "阳", "佳", "颖", "健"
    };
    
    @Override
    public void run(ApplicationArguments args) {
        try {
            // 清空现有数据
            gradeRepository.deleteAll();
            studentRepository.deleteAll();
            courseRepository.deleteAll();
            departmentRepository.deleteAll();
            
            System.out.println("开始初始化数据...");
            
            // 创建院系
            Department dept1 = new Department();
            dept1.setName("计算机科学与技术");
            dept1.setCode("CS");
            dept1.setDescription("计算机科学与技术学院");
            dept1.setEnabled(true);
            departmentRepository.save(dept1);
            
            System.out.println("创建院系1成功");
            
            Department dept2 = new Department();
            dept2.setName("通信工程");
            dept2.setCode("CE");
            dept2.setDescription("通信工程学院");
            dept2.setEnabled(true);
            departmentRepository.save(dept2);
            
            System.out.println("创建院系2成功");
            
            Department dept3 = new Department();
            dept3.setName("数学与统计");
            dept3.setCode("MS");
            dept3.setDescription("数学与统计学院");
            dept3.setEnabled(true);
            departmentRepository.save(dept3);
            
            System.out.println("创建院系3成功");
            
            Department dept4 = new Department();
            dept4.setName("外国语");
            dept4.setCode("FL");
            dept4.setDescription("外国语学院");
            dept4.setEnabled(true);
            departmentRepository.save(dept4);
            
            System.out.println("创建院系4成功");
            
            // 创建课程
            Course course1 = new Course();
            course1.setCourseId("CS101");
            course1.setName("数据库系统");
            course1.setDescription("数据库系统是计算机科学的基础课程，主要介绍数据库设计、SQL语言等内容");
            course1.setDepartment(dept1);
            course1.setCredit(4);
            course1.setHours(64);
            course1.setType("必修课");
            course1.setSemester("2024-2025-1");
            course1.setEnabled(true);
            courseRepository.save(course1);
            
            System.out.println("创建课程1成功");
            
            Course course2 = new Course();
            course2.setCourseId("CS102");
            course2.setName("操作系统");
            course2.setDescription("操作系统是计算机系统的核心软件，主要介绍进程管理、内存管理、文件系统等内容");
            course2.setDepartment(dept1);
            course2.setCredit(3);
            course2.setHours(48);
            course2.setType("必修课");
            course2.setSemester("2024-2025-1");
            course2.setEnabled(true);
            courseRepository.save(course2);
            
            System.out.println("创建课程2成功");
            
            Course course3 = new Course();
            course3.setCourseId("CE101");
            course3.setName("数字电路");
            course3.setDescription("数字电路是通信工程的基础课程，主要介绍数字逻辑、逻辑门电路等内容");
            course3.setDepartment(dept2);
            course3.setCredit(3);
            course3.setHours(48);
            course3.setType("必修课");
            course3.setSemester("2024-2025-1");
            course3.setEnabled(true);
            courseRepository.save(course3);
            
            System.out.println("创建课程3成功");
            
            Course course4 = new Course();
            course4.setCourseId("MS101");
            course4.setName("高等数学");
            course4.setDescription("高等数学是基础课程，主要介绍微积分、线性代数等内容");
            course4.setDepartment(dept3);
            course4.setCredit(4);
            course4.setHours(64);
            course4.setType("必修课");
            course4.setSemester("2024-2025-1");
            course4.setEnabled(true);
            courseRepository.save(course4);
            
            System.out.println("创建课程4成功");
            
            Course course5 = new Course();
            course5.setCourseId("FL101");
            course5.setName("大学英语");
            course5.setDescription("大学英语是基础课程，主要介绍英语听说读写等内容");
            course5.setDepartment(dept4);
            course5.setCredit(4);
            course5.setHours(64);
            course5.setType("必修课");
            course5.setSemester("2024-2025-1");
            course5.setEnabled(true);
            courseRepository.save(course5);
            
            System.out.println("创建课程5成功");
            
            // 创建学生
            int studentCount = 0;
            
            // 计算机科学与技术学院 - 30人
            for (int i = 1; i <= 30; i++) {
                Student student = createStudent("1910" + String.format("%03d", i), "计算机科学与技术", "计科" + (i <= 15 ? "1班" : "2班"), dept1);
                studentRepository.save(student);
                studentCount++;
                System.out.println("创建学生" + studentCount + "成功");
                
                // 创建成绩
                createGrades(student, course1, course2, course4, course5);
            }
            
            // 通信工程学院 - 20人
            for (int i = 1; i <= 20; i++) {
                Student student = createStudent("1960" + String.format("%03d", i), "通信工程", "通信" + (i <= 10 ? "1班" : "2班"), dept2);
                studentRepository.save(student);
                studentCount++;
                System.out.println("创建学生" + studentCount + "成功");
                
                // 创建成绩
                createGrades(student, course3, course4, course5);
            }
            
            // 数学与统计学院 - 15人
            for (int i = 1; i <= 15; i++) {
                Student student = createStudent("1970" + String.format("%03d", i), "数学与应用数学", "数学" + (i <= 8 ? "1班" : "2班"), dept3);
                studentRepository.save(student);
                studentCount++;
                System.out.println("创建学生" + studentCount + "成功");
                
                // 创建成绩
                createGrades(student, course4, course5);
            }
            
            // 外国语学院 - 15人
            for (int i = 1; i <= 15; i++) {
                Student student = createStudent("1980" + String.format("%03d", i), "英语", "英语" + (i <= 8 ? "1班" : "2班"), dept4);
                studentRepository.save(student);
                studentCount++;
                System.out.println("创建学生" + studentCount + "成功");
                
                // 创建成绩
                createGrades(student, course4, course5);
            }
            
            System.out.println("数据初始化完成！共创建" + studentCount + "名学生");
        } catch (Exception e) {
            System.out.println("数据初始化失败：" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // 创建学生
    private Student createStudent(String studentId, String major, String classNumber, Department department) {
        Student student = new Student();
        student.setStudentId(studentId);
        student.setName(generateName());
        student.setGender(random.nextBoolean() ? "男" : "女");
        student.setBirthDate(generateBirthDate());
        student.setPhone(generatePhone());
        student.setEmail(generateEmail(student.getName()));
        student.setDepartment(department);
        student.setMajor(major);
        student.setClassNumber(classNumber);
        student.setAdmissionYear("2024");
        student.setEnabled(true);
        return student;
    }
    
    // 生成随机姓名
    private String generateName() {
        String surname = surnames[random.nextInt(surnames.length)];
        String name = names[random.nextInt(names.length)];
        return surname + name;
    }
    
    // 生成随机出生日期（1998-2000年）
    private String generateBirthDate() {
        int year = 1998 + random.nextInt(3);
        int month = 1 + random.nextInt(12);
        int day = 1 + random.nextInt(28);
        return year + "-" + String.format("%02d", month) + "-" + String.format("%02d", day);
    }
    
    // 生成随机电话号码
    private String generatePhone() {
        return "138" + String.format("%08d", random.nextInt(100000000));
    }
    
    // 生成邮箱
    private String generateEmail(String name) {
        return name.toLowerCase() + "@example.com";
    }
    
    // 创建成绩
    private void createGrades(Student student, Course... courses) {
        for (Course course : courses) {
            Grade grade = new Grade();
            grade.setStudent(student);
            grade.setCourse(course);
            
            // 生成随机成绩（60-100分）
            double score = 60 + random.nextDouble() * 40;
            score = Math.round(score * 10) / 10.0; // 保留一位小数
            grade.setScore(score);
            
            // 根据成绩设置等级
            if (score >= 90) {
                grade.setGradeLevel("优秀");
            } else if (score >= 80) {
                grade.setGradeLevel("良好");
            } else if (score >= 70) {
                grade.setGradeLevel("中等");
            } else if (score >= 60) {
                grade.setGradeLevel("及格");
            } else {
                grade.setGradeLevel("不及格");
            }
            
            grade.setSemester("2024-2025-1");
            grade.setYear("2024");
            grade.setStatus("已发布");
            grade.setRemark("表现" + (score >= 80 ? "优秀" : score >= 60 ? "良好" : "一般"));
            gradeRepository.save(grade);
        }
    }
}