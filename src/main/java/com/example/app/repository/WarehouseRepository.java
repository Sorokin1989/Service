package com.example.app.repository;

import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    Optional<Warehouse> findBySocks(Socks socks);

    List<Warehouse> findBySocksColorAndSocksCottonPartGreaterThan(String color, Integer cottonPart);

    List<Warehouse> findBySocksColorAndSocksCottonPartLessThan(String color, Integer cottonPart);

    List<Warehouse> findBySocksColorAndSocksCottonPartEquals(String color, Integer cottonPart);

    List<Warehouse> findBySocksCottonPartGreaterThan(Integer cottonPart);

    List<Warehouse> findBySocksCottonPartLessThan(Integer cottonPart);

    List<Warehouse> findBySocksCottonPartEquals(Integer cottonPart);


    @Query("SELECT w FROM Warehouse w JOIN FETCH w.socks WHERE w.socks.color = :color")
    List<Warehouse> findBySocksColor(@Param("color")String color);


    @Query("SELECT w from Warehouse  w join fetch w.socks")
    List<Warehouse> findAllWithSocks();
}
