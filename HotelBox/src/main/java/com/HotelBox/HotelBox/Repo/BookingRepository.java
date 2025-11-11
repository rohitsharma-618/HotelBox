package com.HotelBox.HotelBox.Repo;

import com.HotelBox.HotelBox.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking,Long> {

    Optional<Booking> findByBookingConfirmationCode(String bookingConfirmationCode);
}
