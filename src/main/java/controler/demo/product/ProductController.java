package controler.demo.product;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
//🔹 @RestController
//
//代表這個類別是 Spring MVC 的 REST API 控制器。
//裡面的方法回傳的資料（如 Product 或 List<Product>）
//會自動被轉成 JSON 給前端（例如 Vue）。
//
//🔹 @RequestMapping("/products")
//
//指定這個控制器的 URL 路徑前綴是 /products。
//因為你的 application.properties 設定了：
//server.servlet.context-path=/api

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = {"http://localhost:5173","http://127.0.0.1:5173","null"})
//🔹 @CrossOrigin(...)
//
//允許前端跨網域請求（CORS）。
//因為前端（Vue）是跑在 localhost:5173，
//後端是 localhost:8080，不同埠號屬於不同網域。
//不加這個會報「CORS policy」錯誤。
public class ProductController {
    private final ProductRepository repo;
//    建構子注入
//    這是 依賴注入（Dependency Injection），
//    Spring Boot 會自動建立 ProductRepository 實例並注入進來。
//
//    你不用自己 new，
//    Spring 會自動把它注入，因為它被標記為一個 @Repository Bean。
    public ProductController(ProductRepository repo) { this.repo = repo; }

    // 查列表：支援 id / name / price（或價格區間）+ 分頁 + 排序
    // 範例：
    // /api/products?id=3
    // /api/products?name=phone
    // /api/products?price=999.00
    // /api/products?minPrice=500&maxPrice=2000
    // /api/products?name=phone&page=0&size=10&sort=price,desc
    @GetMapping
    public Page<Product> list(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) BigDecimal price,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id,asc") String sort
    ) {
//    	📘 Step 1: 解析排序與分頁
//    	讓你可指定排序欄位與方向，例如：
//
//    	sort=id,asc
//
//    	sort=price,desc
//
//    	建立 Pageable 物件，後面會交給 JPA 用於分頁。
        String[] s = sort.split(",");
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(Sort.Direction.fromString(s[1]), s[0]));
//      Step 2: 建立 Specification（查詢條件）
//      Specification 是 Spring Data JPA 提供的動態條件查詢機制。
//
//      Specification.where(null) 表示起始條件是空的。
        //Specification.where(null)代表目前「沒有條件」。
        Specification<Product> spec = Specification.where(null);
//        🧱 一、Specification 是什麼？
//
//        在 Spring Data JPA 裡，Specification<T> 是一個條件構造器介面。
//        它可以把 Java 物件的屬性動態地轉換成 SQL 的 WHERE 條件。
        
//        
//        二、Lambda 內部 (root, q, cb) 是什麼？
//
//        這三個參數是 Specification 的標準接口：
//
//        Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb);
//
//        參數	類型	代表什麼
//        root	Root<T>	代表要查的實體類別（這裡是 Product）
//        q (或 query)	CriteriaQuery	代表整個查詢語句（用來加排序或 distinct）
//        cb	CriteriaBuilder	一個工廠物件，用來建立條件（例如 =、>、<、like）
//        三、cb.equal(root.get("id"), id) 做什麼？
//        這是用 CriteriaBuilder 生成一個 SQL 條件：
//        WHERE id = ?
//        root.get("id")：取得 Product 實體的「id 屬性」。
//        cb.equal(x, y)：代表 SQL 的 x = y 條件。
//        假設你傳進來的 id = 3，
//        Hibernate 會自動生成：
//        SELECT * FROM products WHERE id = 3;
        if (id != null) {
            spec = spec.and((root, q, cb) -> cb.equal(root.get("id"), id));
        }
        if (name != null && !name.isBlank()) {
            // 模糊查不分大小寫
            spec = spec.and((root, q, cb) ->
                    cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
        }
        if (price != null) {
            // 價格等於
            spec = spec.and((root, q, cb) -> cb.equal(root.get("price"), price));
        }
        if (minPrice != null) {
            spec = spec.and((root, q, cb) -> cb.greaterThanOrEqualTo(root.get("price"), minPrice));
        }
        if (maxPrice != null) {
            spec = spec.and((root, q, cb) -> cb.lessThanOrEqualTo(root.get("price"), maxPrice));
        }
//        📘 Step 4: 執行查詢
        // 若完全沒帶任何條件，spec 會是 null → 直接查全部
//        如果完全沒有帶任何條件 → 查全部。
//
//        若有任何查詢條件 → 用 findAll(spec, pageable) 查。
//
//        這裡的 findAll(spec, pageable) 來自 JpaSpecificationExecutor 介面。
        return (spec == null) ? repo.findAll(pageable) : repo.findAll(spec, pageable);
    }

    // 單筆
    @GetMapping("/{id}")
    public Product get(@PathVariable Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
    }

    // 新增
    @PostMapping
    public Product create(@RequestBody Product p) { return repo.save(p); }

    // 修改
    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p) {
        return repo.findById(id).map(e -> {
            e.setName(p.getName());
            e.setPrice(p.getPrice());
            return repo.save(e);
        }).orElseThrow(() -> new IllegalArgumentException("Product not found: " + id));
    }

    // 刪除
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { repo.deleteById(id); }
}