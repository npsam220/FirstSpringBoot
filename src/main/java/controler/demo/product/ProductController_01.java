package controler.demo.product;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
//表示這是一個 RESTful 控制器，會自動把方法的回傳結果轉成 JSON 格式 輸出給瀏覽器或前端。
//與傳統的 @Controller 不同，它不會回傳 JSP / HTML，而是直接回傳資料。
@RequestMapping("/products_01")
public class ProductController_01 {
    private final ProductRepository repo;

    public ProductController_01(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Product> list() {
        return repo.findAll();
    }

    @PostMapping
    public Product create(@RequestBody Product p) {
        return repo.save(p);
    }
    //設定這個 Controller 所有 API 的共同路徑開頭是 /products。
    //✅ 所以：

   // @GetMapping → 對應 /products (GET)

   // @PostMapping → 對應 /products (POST)
}