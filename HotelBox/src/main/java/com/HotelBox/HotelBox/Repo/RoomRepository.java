package com.HotelBox.HotelBox.Repo;

import com.HotelBox.HotelBox.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    @Query("SELECT DISTINCT r.roomType From Room r")
    List<String> findDistinctRoomTypes();

    @Query("SELECT r FROM Room r WHERE r.id NOT IN (SELECT b.room.id FROM Booking b)")
    List<Room> getAllAvailableRooms();

    @Query("SELECT r FROM Room r " +
            "WHERE r.roomType LIKE :roomType " +
            "AND r.id NOT IN (" +
            "SELECT bk.room.id FROM Booking bk " +
            "WHERE bk.checkInDate <= :checkOutDate " +
            "AND bk.checkOutDate >= :checkInDate" +
            ")")
    List<Room> findAvailableRoomsByDateAndTypes(
            @Param("checkInDate") LocalDate checkInDate,
            @Param("checkOutDate") LocalDate checkOutDate,
            @Param("roomType") String roomType);
}
