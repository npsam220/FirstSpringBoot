package controler.demo.student;

import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;
//Controller（增刪查改＋分頁查詢）
@RestController
@RequestMapping("/students")
@CrossOrigin(origins = {"http://localhost:5173","http://127.0.0.1:5173","null"}) // 視情況增減
public class StudentController {

    private final StudentRepository repo;
    public StudentController(StudentRepository repo) { this.repo = repo; }

    // 查列表：支援 ?q=關鍵字&className=三年二班&page=0&size=10&sort=studentId,desc
    @GetMapping
    public Page<Student> list(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(required = false) String className,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "studentId,asc") String sort) {

        String[] s = sort.split(",");
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(s[1]), s[0]));

        if (className != null && !className.isBlank()) {
            return repo.findByClassName(className, pageable);
        }
        return q.isBlank() ? repo.findAll(pageable)
                           : repo.findByStudentNameContainingIgnoreCase(q, pageable);
    }

    // 查單筆
    @GetMapping("/{id}")
    public Student get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    // 新增
    @PostMapping
    public Student create(@Valid @RequestBody Student s) {
        return repo.save(s);
    }

    // 修改
    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @Valid @RequestBody Student s) {
        return repo.findById(id).map(e -> {
            e.setStudentName(s.getStudentName());
            e.setClassName(s.getClassName());
            e.setGrade(s.getGrade());
            return repo.save(e);
        }).orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    // 刪除
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
