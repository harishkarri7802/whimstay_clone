package com.whimstay.entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
public class Location {
    private String id;
    private String address;
    private String city;
    private String state;
    private String country;
}
