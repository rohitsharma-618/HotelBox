package com.HotelBox.HotelBox.Service.Interface;

import com.HotelBox.HotelBox.dto.LoginRequest;
import com.HotelBox.HotelBox.dto.Response;
import com.HotelBox.HotelBox.entity.User;

public interface IUserService {

    Response register (User user);

    Response login (LoginRequest loginRequest);

    Response getAllUsers();

    Response getUserBookingHistory(String userId);

    Response deleteUser(String userId);

    Response getUserById (String userId);

    Response getMyInfo (String userId);

}
