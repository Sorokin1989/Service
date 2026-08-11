package com.example.app.repository;

import com.example.app.dto.SocksQuantityDto;
import com.example.app.entity.Socks;
import com.example.app.entity.Warehouse;
import com.example.app.enums.CompareOperation;
import org.apache.catalina.LifecycleState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.awt.*;
import java.util.List;
import java.util.Optional;

@Repository
public interface SocksRepository extends JpaRepository<Socks, Long> {

    Optional<Socks> findByColorAndCottonPart(String color, Integer cottonPart);

    List<Socks> findByColor(String color);

    List<Socks> findByCottonPart(Integer cottonPart);




    @Query("SELECT NEW com.example.app.dto.SocksQuantityDto(" +
            "   w.socks.color, " +
            "   w.socks.cottonPart, " +
            "   w.quantity" +
            ") " +
            "FROM Warehouse w " +
            "WHERE (:color IS NULL OR w.socks.color = :color) " +
            "AND (" +
            "   (:operation = 'moreThan' AND w.socks.cottonPart > :cottonPart) " +
            "   OR (:operation = 'lessThan' AND w.socks.cottonPart < :cottonPart) " +
            "   OR (:operation = 'equal' AND w.socks.cottonPart = :cottonPart) " +
            "   OR (:operation IS NULL AND :cottonPart IS NULL) " +
            ")")
    List<SocksQuantityDto> findByFilter(@Param("color") String color,
                                        @Param("operation") String operation,
                                        @Param("cottonPart") Integer cottonPart);

    boolean existsByColorAndCottonPart(String color, Integer cottonPart);
}