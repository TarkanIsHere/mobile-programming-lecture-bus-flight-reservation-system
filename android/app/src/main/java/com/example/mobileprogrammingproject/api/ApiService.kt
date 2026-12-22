package com.example.mobileprogrammingproject.api

import com.example.mobileprogrammingproject.entities.AddBusRequest
import com.example.mobileprogrammingproject.entities.AddFlightRequest
import com.example.mobileprogrammingproject.entities.Bus
import com.example.mobileprogrammingproject.entities.BusExpedition
import com.example.mobileprogrammingproject.entities.Flight
import com.example.mobileprogrammingproject.entities.FlightReservation
import com.example.mobileprogrammingproject.entities.FlightReservationRequest
import com.example.mobileprogrammingproject.entities.FlightReservationRequestF
import com.example.mobileprogrammingproject.entities.FlightReservationResponse
import com.example.mobileprogrammingproject.entities.LoginRequest
import com.example.mobileprogrammingproject.entities.LoginResponse
import com.example.mobileprogrammingproject.entities.Reservation
import com.example.mobileprogrammingproject.entities.ReservationResponse
import com.example.mobileprogrammingproject.entities.SignUpRequest
import com.example.mobileprogrammingproject.models.ReservationRequest
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query


interface ApiService {
    @GET("api/flights")
    suspend fun getFlights(): List<Flight>

    @GET("api/bus")
    suspend fun getBusList(): List<Bus>


    @POST("/api/auth/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @POST("api/flights/add")
    suspend fun addFlight(@Body request: AddFlightRequest): Response<Void>


    @POST("api/bus/add")
    suspend fun addBus(@Body request: AddBusRequest): Response<Void>

    @GET("api/bus/all")
    suspend fun getAllBus(): List<Bus>

    @DELETE("api/bus/delete/{id}")
    suspend fun deleteBus(@Path("id") id: Long): Response<Void>


    @GET("api/flights/all")
    suspend fun getAllFlights(): List<Flight>

    @DELETE("api/flights/delete/{id}")
    suspend fun deleteFlight(@Path("id") id: Long): Response<Void>


    @POST("/api/reservations/reserve")
    suspend fun reserveSeat(@Body request: ReservationRequest): Response<ReservationResponse>

    @GET("/api/reservations/{busId}")
    suspend fun getReservedSeats(@Path("busId") busId: Long): List<ReservationResponse>


    @GET("/api/reservations/user/{userId}")
    suspend fun getReservationsByUser(@Path("userId") userId: Long): List<ReservationResponse>


    @DELETE("api/reservations/cancel/{reservationId}")
    suspend fun cancelReservation(@Path("reservationId") reservationId: Long): Response<Void>


    @GET("/api/reservations/user/{userId}")
    suspend fun getUserReservations(@Path("userId") userId: Long): List<Reservation>







    @GET("flight-reservations/flight/{flightId}")
    suspend fun getReservedSeatsForFlight(@Path("flightId") flightId: Long): List<FlightReservation>







    @GET("api/flight-reservations/user/{userId}")
    suspend fun getUserFlightReservations(@Path("userId") userId: Long): List<FlightReservation>

    @POST("api/flight-reservations/reserve")
    suspend fun reserveFlight(@Body request: FlightReservationRequest): Response<FlightReservation>

    @DELETE("api/flight-reservations/{id}")
    suspend fun cancelFlightReservation(@Path("id") id: Long): Response<Void>

    @GET("api/flight-reservations/{flightId}")
    suspend fun getFlightReservations(
        @Path("flightId") flightId: Long
    ): List<FlightReservationResponse>


    @GET("api/flight-reservations/user/{userId}")
    suspend fun getUserFlights(@Path("userId") userId: Long): List<FlightReservation>


    @GET("api/bus/search")
    suspend fun searchBus(
        @Query("from") from: String,
        @Query("to") to: String,
        @Query("date") date: String
    ): List<Bus>


    @GET("api/flights/search")
    suspend fun searchFlight(
        @Query("from") from: String,
        @Query("to") to: String,
        @Query("date") date: String
    ): List<Flight>


    @POST("api/auth/signup")
    suspend fun signUp(
        @Body request: SignUpRequest
    ): Response<ResponseBody>

    @GET("api/reservations/reservations/{busId}")
    suspend fun getReservedSeats(
        @Path("busId") busId: Long,
        @Query("date") date: String
    ): List<String>



    @GET("api/flight-reservations/{flightId}/reserved-seats")
    suspend fun getReservedSeatsF(
        @Path("flightId") flightId: Long,
        @Query("date") date: String
    ): List<String>

    @POST("api/flight-reservations/reserve")
    suspend fun reserveSeat(
        @Body request: FlightReservationRequestF
    )

}
