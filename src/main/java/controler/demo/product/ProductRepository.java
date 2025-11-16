package controler.demo.product;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProductRepository
        extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
}
//extends JpaRepository<Product, Long>
//JpaRepository 是一個 泛型介面（Generic Interface）。
//它有兩個型別參數：
//JpaRepository<實體類別, 主鍵型別>
//spring 會自動幫你生成對應的 SQL 操作。
//
//🔹 3️ 內建的方法（不用寫 SQL）
//
//因為你繼承了 JpaRepository，Spring 會自動幫你實作常見資料庫操作。
//你可以直接在 ProductController 呼叫這些方法。
//
//方法名稱	功能	對應 SQL
//findAll()	查詢所有資料	SELECT * FROM products
//findById(Long id)	查詢單筆資料	SELECT * FROM products WHERE id = ?
//save(Product p)	新增或更新資料	INSERT INTO ... / UPDATE ...
//deleteById(Long id)	刪除資料	DELETE FROM products WHERE id = ?
//count()	計算筆數	SELECT COUNT(*) FROM products
//existsById(Long id)	檢查是否存在	SELECT 1 FROM products WHERE id = ?