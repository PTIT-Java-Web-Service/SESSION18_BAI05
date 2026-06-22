package com.re.ss18.review;

import com.re.ss18.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByProductOrderByCreatedDateDesc(Product product);
    boolean existsByUserAndProduct(com.re.ss18.user.User user, Product product);
}
