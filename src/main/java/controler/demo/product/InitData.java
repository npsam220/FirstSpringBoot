package controler.demo.product;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class InitData {
    @Bean
    CommandLineRunner seed(ProductRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Product("iPhone", new BigDecimal("28900")));
                repo.save(new Product("Android Phone", new BigDecimal("15900")));
                repo.save(new Product("Laptop", new BigDecimal("39900")));
            }
        };
    }
}
//1.檔案角色：應用啟動初始化器
//@Configuration：
//告訴 Spring 這是一個 設定類別（Configuration Class），
//裡面可以宣告 @Bean，由 Spring 在啟動時執行或建立。
//
//InitData 類別的目的是：
//在專案啟動時自動檢查資料庫是否有資料，若沒有則插入預設值。

//2️ @Bean 與 CommandLineRunner
//@Bean
//CommandLineRunner seed(ProductRepository repo) {
//@Bean
//→ 告訴 Spring：「這是一個要註冊到容器中的元件」。
//
//CommandLineRunner
//→ 是 Spring Boot 內建的一個介面，
//它會在 應用程式啟動完成後 自動執行。
//
//也就是說，只要你建立一個 CommandLineRunner Bean，
//當 Spring Boot 啟動時，就會自動執行裡面的程式碼。


//args -> { ... }
//是 Java Lambda 語法，代表一個匿名函式。
//它等價於：
//
//new CommandLineRunner() {
//    @Override
//    public void run(String... args) {
//        // 這裡的內容
//    }
//}