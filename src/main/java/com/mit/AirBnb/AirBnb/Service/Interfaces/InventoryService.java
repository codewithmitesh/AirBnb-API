package com.mit.AirBnb.AirBnb.Service.Interfaces;

import com.mit.AirBnb.AirBnb.Dto.*;
import com.mit.AirBnb.AirBnb.Dto.HotelPriceDTO;
import com.mit.AirBnb.AirBnb.Dto.HotelSearchRequest;
import com.mit.AirBnb.AirBnb.Dto.InventoryDTO;
import com.mit.AirBnb.AirBnb.Dto.UpdateInventoryRequestDTO;
import com.mit.AirBnb.AirBnb.Entities.RoomEntity;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {
    void initializeRoomForAYear(RoomEntity room);

    void deleteAllInventories(RoomEntity room);

    Page<HotelPriceDTO> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDTO> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDTO updateInventoryRequestDto);
}
