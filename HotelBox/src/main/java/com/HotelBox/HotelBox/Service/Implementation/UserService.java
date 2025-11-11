package com.HotelBox.HotelBox.Service.Implementation;


import com.HotelBox.HotelBox.Repo.UserRepository;
import com.HotelBox.HotelBox.Service.Interface.IUserService;
import com.HotelBox.HotelBox.dto.LoginRequest;
import com.HotelBox.HotelBox.dto.Response;
import com.HotelBox.HotelBox.dto.UserDTO;
import com.HotelBox.HotelBox.entity.User;
import com.HotelBox.HotelBox.exception.OurException;
import com.HotelBox.HotelBox.utils.JWTUtils;
import com.HotelBox.HotelBox.utils.Utils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JWTUtils jwtUtils;
    @Autowired
    private AuthenticationManager authenticationManager;


    @Override
    public Response register(User user) {
      Response response = new Response();
      try {
          if (user.getRole() == null || user.getRole().isBlank()) {
              user.setRole("USER");
          }
          if (userRepository.existsByEmail(user.getEmail())) {
              throw new OurException(user.getEmail() + " " + "Already Exists");
          }
          user.setPassword(passwordEncoder.encode(user.getPassword()));
          User savedUser= userRepository.save(user);
          UserDTO userDTO = Utils.mapUserEntityToUserDTO(savedUser);

          response.setStatusCode(200);
          response.setUser(userDTO);
          response.setMessage("Successfully");

      }catch (OurException e) {
          response.setStatusCode(400);
          response.setMessage(e.getMessage());

      }catch (Exception e){
          response.setStatusCode(500);
          response.setMessage("Error Saving a User" + e.getMessage());

      }
      return response;
    }

    @Override
    public Response login(LoginRequest loginRequest) {
        Response response = new Response();
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
            var user = userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(()-> new OurException("User Not Found"));
            var token = jwtUtils.generateToken(user);

            response.setToken(token);
            response.setExpirationTime("7 Days");
            response.setRole(user.getRole());
            response.setMessage("Successfully");
            response.setStatusCode(200);


        }catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        }catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Error Logging a User" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response getAllUsers() {
        Response response = new Response();
        try {
            List<User> userList = userRepository.findAll();
            List<UserDTO> userDTOList = Utils.mapUserListEntityToUserListDTO(userList);
            response.setMessage("Successfully");
            response.setStatusCode(200);


        }catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Error Getting all Users" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response getUserBookingHistory(String userId) {
        Response response = new Response();

        try {
            User user = userRepository.findById(Long.valueOf(userId)).orElseThrow(()-> new OurException("User Not Found"));
            UserDTO userDTO = Utils.mapUserEntityToUserDTOPlusUserBookingsAndRoom(user);

            response.setMessage("Successfully");
            response.setStatusCode(200);
            response.setUser(userDTO);


        }catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        }catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Error getting User Bookings" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response deleteUser(String userId) {
        Response response = new Response();

        try {
            userRepository.findById(Long.valueOf(userId)).orElseThrow(()-> new OurException("User Not Found"));
            userRepository.deleteById(Long.valueOf(userId));

            response.setMessage("Successfully");
            response.setStatusCode(200);


        }catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        }catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Error Deleting User" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response getUserById(String userId) {
        Response response = new Response();

        try {
            User user = userRepository.findById(Long.valueOf(userId)).orElseThrow(()-> new OurException("User Not Found"));
            UserDTO userDTO = Utils.mapUserEntityToUserDTO(user);

            response.setMessage("Successfully");
            response.setStatusCode(200);
            response.setUser(userDTO);

        }catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        }catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Error Getting a User by Id" + e.getMessage());

        }
        return response;
    }

    @Override
    public Response getMyInfo(String email) {
        Response response = new Response();

        try {
            User user = userRepository.findByEmail(email).orElseThrow(()-> new OurException("User Not Found"));
            UserDTO userDTO = Utils.mapUserEntityToUserDTO(user);

            response.setMessage("Successfully");
            response.setStatusCode(200);
            response.setUser(userDTO);

        }catch (OurException e) {
            response.setStatusCode(404);
            response.setMessage(e.getMessage());

        }catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Error Getting a User info" + e.getMessage());

        }
        return response;
    }
}
