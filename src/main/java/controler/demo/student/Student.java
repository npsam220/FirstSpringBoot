package controler.demo.student;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "Student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // StudentId 自動遞增
    @Column(name = "StudentId")
    private Long studentId;

    @NotBlank
    @Size(max = 100)
    @Column(name = "StudentName", nullable = false, length = 100)
    private String studentName;

    @NotBlank
    @Size(max = 50)
    @Column(name = "Class", nullable = false, length = 50) // DB 欄位叫 Class
    private String className;

    @NotNull
    @Min(1) @Max(12) // 例：1~12 年級；若你想用 A/B/C 成績可改成字串
    @Column(name = "Grade", nullable = false)
    private Integer grade;

    public Student() {}
    public Student(String studentName, String className, Integer grade) {
        this.studentName = studentName;
        this.className = className;
        this.grade = grade;
    }

    public Long getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getClassName() { return className; }
    public Integer getGrade() { return grade; }

    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public void setClassName(String className) { this.className = className; }
    public void setGrade(Integer grade) { this.grade = grade; }
}
