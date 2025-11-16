package controler.demo.product;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity //告訴 JPA「這是一個可映射到資料庫的實體類
@Table(name = "products") //指定實際的表名稱叫 products。若沒寫，JPA 會自動用類名 Product（變小寫）作為表名。
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//讓 MySQL 自動遞增（auto_increment），每新增一筆會自動給新的 id 值。
    private Long id;

    @Column(nullable = false, length = 100)//nullable = false → 不允許為 NULL（相當於 NOT NULL）。length = 100 → 最大長度 100 個字元（VARCHAR(100)）。
    private String name;

    @Column(precision = 12, scale = 2, nullable = false)//precision = 12, scale = 2 → 小數精度設定（例如 9999999999.99）。
    private BigDecimal price;
    //無參數建構子（JPA 規定必須有）→ 讓 Hibernate 反射時能建立物件。
    public Product() {}
    //有參數建構子 → 程式中手動建立物件時可直接給值。
    public Product(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }
    //這些方法提供外部類別對欄位的存取與修改。
    //Spring JPA 會用這些 Getter/Setter 自動把資料表欄位值轉換成物件屬性。
    public Long getId() { return id; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
