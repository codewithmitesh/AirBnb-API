package com.mit.AirBnb.AirBnb.Service.Interfaces;

import com.mit.AirBnb.AirBnb.Dto.ProfileUpdateRequestDTO;
import com.mit.AirBnb.AirBnb.Dto.UserDTO;
import com.mit.AirBnb.AirBnb.Entities.UserEntity;

public interface UserService {
    UserEntity getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDTO profileUpdateRequestDto);

    UserDTO getMyProfile();
}
