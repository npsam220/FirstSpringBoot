package controler.demo.student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InitStudentData {
    @Bean
    CommandLineRunner seedStudents(StudentRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Student("王小明", "三年二班", 3));
                repo.save(new Student("林小華", "三年二班", 3));
                repo.save(new Student("張美玲", "三年一班", 3));
                repo.save(new Student("李大中", "四年一班", 4));
                repo.save(new Student("陳俊豪", "四年二班", 4));
                repo.save(new Student("黃詩涵", "五年一班", 5));
                repo.save(new Student("吳政達", "五年二班", 5));
                repo.save(new Student("許嘉文", "六年一班", 6));
                repo.save(new Student("鄭欣怡", "六年二班", 6));
                repo.save(new Student("劉冠廷", "三年三班", 3));
                repo.save(new Student("簡雅婷", "四年三班", 4));
                repo.save(new Student("洪家瑋", "五年三班", 5));
                repo.save(new Student("陳怡君", "六年三班", 6));
                repo.save(new Student("李育豪", "三年一班", 3));
                repo.save(new Student("張雅惠", "三年二班", 3));
            }
        };
    }
}
