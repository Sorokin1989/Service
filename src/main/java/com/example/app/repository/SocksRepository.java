package com.example.app.repository;

import com.example.app.entity.Socks;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SocksRepository extends JpaRepository<Socks, Long> {

    Optional<Socks> findByColorAndCottonPart(String color, Integer cottonPart);
}
