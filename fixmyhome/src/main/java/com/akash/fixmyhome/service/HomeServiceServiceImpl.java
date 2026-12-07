
package com.akash.fixmyhome.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.akash.fixmyhome.model.HomeService;
import com.akash.fixmyhome.repo.HomeServiceRepo;

@Service
public class HomeServiceServiceImpl implements HomeServiceService {

    @Autowired
    private HomeServiceRepo repo;

    @Override
    public HomeService addService(HomeService service) {
        return repo.save(service);
    }

    @Override
    public List<HomeService> getAllServices() {
        return repo.findAll();
    }

    @Override
    public HomeService getServiceById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public HomeService updateService(int id, HomeService service) {

        HomeService existing = repo.findById(id).orElse(null);

        if (existing != null) {
            existing.setServiceName(service.getServiceName());
            existing.setCategory(service.getCategory());
            existing.setPrice(service.getPrice());
            existing.setDescription(service.getDescription());

            return repo.save(existing);
        }

        return null;
    }

    @Override
    public void deleteService(int id) {
        repo.deleteById(id);
    }
}
