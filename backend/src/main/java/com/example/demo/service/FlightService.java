package com.example.demo.service;

import com.example.demo.dto.AddFlightRequest;
import com.example.demo.model.Flight;
import com.example.demo.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    public List<Flight> getAllFlights() {
        return repository.findAll();
    }


    public void addFlight(AddFlightRequest req) {

        Flight f = new Flight();

        f.setDeparture_city(req.departure_city);
        f.setArrival_city(req.arrival_city);
        f.setCapacity(req.capacity);
        f.setPrice(req.price);
        f.setTrip_duration(req.trip_duration);
        f.setSeat_type(req.seat_type);
        f.setCompany_logo_url(req.company_logo_url);
        f.setDate(LocalDate.parse(req.date));
        f.setDeparture_time(LocalTime.parse(req.departure_time));
        f.setArrival_time(LocalTime.parse(req.arrival_time));

        repository.save(f);
    }



    public List<Flight> searchFlight(String from, String to, LocalDate date) {
        return repository.searchFlight(from, to, date);
    }




    public void deleteFlight(Long id) {
        repository.deleteById(id);
    }

}
