package com.om.user.service.feignclients;

import com.om.user.service.dtos.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "HOTEL-SERVICE")
public interface IHotelFeignClient {
    @GetMapping("/hotel/getHotel/{hotelId}")
    Hotel getHotel(@PathVariable String hotelId);
}
