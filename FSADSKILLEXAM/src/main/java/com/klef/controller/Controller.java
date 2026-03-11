package com.klef.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.model.Delivery;
import com.klef.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class Controller {

    @Autowired
    DeliveryService service;

    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery d) {
        return service.addDelivery(d);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable int id) {
        service.deleteDelivery(id);
        return "Delivery Deleted";
    }
}