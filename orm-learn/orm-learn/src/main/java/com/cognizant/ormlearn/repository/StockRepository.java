package com.cognizant.ormlearn.repository;

import com.cognizant.ormlearn.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public interface StockRepository extends JpaRepository<Stock, Integer> {

    // 1.stock details of Facebook in Sep 2019
    List<Stock> findByCodeAndDateBetween(String code, Date startDate, Date endDate);

    // 2. Get all Google stock where close > 1250
    List<Stock> findByCodeAndCloseGreaterThan(String code, BigDecimal price);

    // 3. Get top 3 days with high vol
    List<Stock> findTop3ByOrderByVolumeDesc();

    // 4. Get top 3 Netflix stocks with low closing price
    List<Stock> findTop3ByCodeOrderByCloseAsc(String code);
}
