package com.mit.AirBnb.AirBnb.Dto;

import com.mit.AirBnb.AirBnb.Enums.Gender;
import lombok.Data;

@Data
public class GuestDTO {
    private Long id;
    private String name;
    private Gender gender;
    private Integer age;
}
