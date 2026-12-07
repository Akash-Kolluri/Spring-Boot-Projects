
package com.akash.fixmyhome.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.akash.fixmyhome.model.HomeService;
import com.akash.fixmyhome.service.HomeServiceService;

@RestController
@RequestMapping("/services")
public class HomeServiceController {

    @Autowired
    private HomeServiceService service;

    // Add Service
    @PostMapping
    public HomeService addService(@RequestBody HomeService homeService) {
        return service.addService(homeService);
    }

    // Get All Services
    @GetMapping
    public List<HomeService> getAllServices() {
        return service.getAllServices();
    }

    // Get Service By ID
    @GetMapping("/{id}")
    public HomeService getServiceById(@PathVariable int id) {
        return service.getServiceById(id);
    }

    // Update Service
    @PutMapping("/{id}")
    public HomeService updateService(@PathVariable int id,
                                     @RequestBody HomeService homeService) {
        return service.updateService(id, homeService);
    }

    // Delete Service
    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable int id) {
        service.deleteService(id);
        return "Service deleted successfully";
    }
}
