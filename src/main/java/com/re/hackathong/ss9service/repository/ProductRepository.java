package com.re.hackathong.ss9service.repository;

import com.re.hackathong.ss9service.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Tìm sản phẩm theo SKU
     */
    Optional<Product> findBySku(String sku);

    /**
     * Xuất kho: Giảm số lượng bằng Query trực tiếp
     * Không kéo object lên JVM - Tối ưu performance
     */
    @Modifying
    @Transactional
    @Query(
        value = "UPDATE products SET quantity = quantity - :quantity WHERE sku = :sku AND quantity >= :quantity",
        nativeQuery = true
    )
    int decrementQuantityBySku(
        @Param("sku") String sku,
        @Param("quantity") Long quantity
    );

    /**
     * Nhập kho: Tăng số lượng bằng Query trực tiếp
     */
    @Modifying
    @Transactional
    @Query(
        value = "UPDATE products SET quantity = quantity + :quantity WHERE sku = :sku",
        nativeQuery = true
    )
    int incrementQuantityBySku(
        @Param("sku") String sku,
        @Param("quantity") Long quantity
    );

    /**
     * Kiểm kê: Lấy danh sách sản phẩm có tồn kho thấp (quantity < 5)
     */
    @Query("SELECT p FROM Product p WHERE p.quantity < 5")
    List<Product> findLowStockProducts();
}

