package com.whimstay.service;

import com.whimstay.dto.PropertyDto;
import com.whimstay.entity.Property;
import org.springframework.stereotype.Service;

import java.util.List;


public interface PropertyService {
    public PropertyDto createProperty(PropertyDto propertyDto);
    public List<PropertyDto> getAllMyProperty();
    public void deleteMyProperty(String id);
    public PropertyDto updateProperty(String id,PropertyDto propertyDto);
    public PropertyDto findByPropertyId(String id);
}
