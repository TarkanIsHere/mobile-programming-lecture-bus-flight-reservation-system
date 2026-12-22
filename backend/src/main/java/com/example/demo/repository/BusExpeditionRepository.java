package com.example.demo.repository;

import com.example.demo.model.BusExpedition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


import com.example.demo.model.BusExpedition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BusExpeditionRepository extends JpaRepository<BusExpedition, Long> {

    @Query("SELECT b FROM BusExpedition b WHERE " +
            "b.departure_city = :from AND " +
            "b.arrival_city = :to AND " +
            "b.date = :date")
    List<BusExpedition> searchBus(
            @Param("from") String from,
            @Param("to") String to,
            @Param("date") LocalDate date
    );


}
