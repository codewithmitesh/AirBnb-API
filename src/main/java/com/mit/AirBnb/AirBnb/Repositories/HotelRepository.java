package com.mit.AirBnb.AirBnb.Repositories;

import com.mit.AirBnb.AirBnb.Entities.HotelEntity;
import com.mit.AirBnb.AirBnb.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<HotelEntity,Long> {
    List<HotelEntity> findByOwner(UserEntity user);
}
