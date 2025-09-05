package com.om.user.service.feignclients;

import com.om.user.service.dtos.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(url = "http://localhost:8083/v1" ,name = "Hotel-Service")
public interface IHotelFeignClient {
    @GetMapping("/getHotel/{hotelId}")
    Hotel getHotel(@PathVariable String hotelId);
}
