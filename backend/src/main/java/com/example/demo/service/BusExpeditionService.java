package com.example.demo.service;

import com.example.demo.dto.AddBusRequest;
import com.example.demo.model.BusExpedition;
import com.example.demo.repository.BusExpeditionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class BusExpeditionService {

    private final BusExpeditionRepository repository;

    public BusExpeditionService(BusExpeditionRepository repository) {
        this.repository = repository;
    }

    public List<BusExpedition> getAllBusExpeditions() {
        return repository.findAll();
    }

    public List<BusExpedition> getAllBus() {
        return repository.findAll();
    }

    public void deleteBus(Long id) {
        repository.deleteById(id);
    }
    public List<BusExpedition> searchBus(String from, String to, LocalDate date) {
        return repository.searchBus(from, to, date);
    }



    public void addBus(AddBusRequest req) {
        BusExpedition b = new BusExpedition();

        b.setDeparture_city(req.departure_city);
        b.setArrival_city(req.arrival_city);
        b.setCompany_name(req.company_name);
        b.setCapacity(req.capacity);
        b.setPrice(req.price);
        b.setTrip_duration(req.trip_duration);
        b.setSeat_type(req.seat_type);
        b.setCompany_logo_url(req.company_logo_url);
        b.setDate(LocalDate.parse(req.date));
        b.setDeparture_time(LocalTime.parse(req.departure_time));
        b.setArrival_time(LocalTime.parse(req.arrival_time));

        repository.save(b);
    }
}
