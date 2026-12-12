package com.thoughtprocessing.dto;

import com.thoughtprocessing.model.ProfileEntity;
import com.thoughtprocessing.model.ShippingAddressEntity;


import java.time.LocalDate;

public class ShippingUserProfileMapper {
    public static ProfileDTO toDTO(ProfileEntity entity)
    {
        ProfileDTO dto = new ProfileDTO();
        dto.setUserId(entity.getUserId());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setMobileNumber(entity.getMobileNumber());
        dto.setEmail(entity.getEmail());
        /*dto.setBirthDate(entity.getBirthDate() != null ? LocalDate.parse(entity.getBirthDate().toString()) : null);*/
        dto.setBirthday(entity.getBirthday());
        dto.setGender(entity.getGender());
        return dto;
    }

    public static ProfileEntity toEntity(ProfileDTO dto) {
        return new ProfileEntity(
                dto.getUserId(),
                dto.getFirstName(),
                dto.getLastName(),
                dto.getMobileNumber(),
                dto.getEmail(),
                dto.getBirthday(),
                dto.getGender() );
    }
    public static ShippingAddressDto toDTO(
            ShippingAddressEntity entity) {

        ShippingAddressDto dto =
                new ShippingAddressDto();

        dto.setId(entity.getId());
        dto.setUserId(entity.getUserId());
        dto.setFullName(entity.getFullName());
        dto.setMobileNumber(entity.getMobileNumber());
        dto.setPincode(entity.getPincode());
        dto.setCity(entity.getCity());
        dto.setState(entity.getState());
        dto.setBuildingName(entity.getBuildingName());
        dto.setStreetName(entity.getStreetName());
        dto.setLandmark(entity.getLandmark());
        dto.setAddressType(entity.getAddressType());
        dto.setUseDefault(entity.isUseDefault());

        return dto;
    }
}
