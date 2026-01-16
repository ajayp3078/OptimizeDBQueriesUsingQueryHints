package com.OptimizeDBQueriesUsingQueryHints.repository;

import com.OptimizeDBQueriesUsingQueryHints.entity.Product;
import jakarta.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {

    @QueryHints({
            @QueryHint(name="org.hibernate.readOnly",value = "true"),
            @QueryHint(name="org.hibernate.fetchSize",value = "100"),
            @QueryHint(name="org.hibernate.cacheable",value = "true"),
            @QueryHint(name="jakarta.persistence.cache.retrieveMode",value = "USE"),
            @QueryHint(name="jakarta.persistence.cache.storeMode",value = "USE"),
            @QueryHint(name="jakarta.persistence.query.timeout",value = "1000")
    })
    List<Product> findByPriceGreaterThan(double price);

}
