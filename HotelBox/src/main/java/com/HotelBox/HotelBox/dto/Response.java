package com.HotelBox.HotelBox.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response {

    private int statusCode;
    private String message;

    private String token;
    private String role;
    private String expirationTime;
    private String bookingConfirmationCode;
    private UserDTO user;
    private RoomDTO Room;
    private BookingDTO booking;
    private List<UserDTO> userlist;
    private List<RoomDTO> roomList;
    private List<BookingDTO> bookingList;
}
