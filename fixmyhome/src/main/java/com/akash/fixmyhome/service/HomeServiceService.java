
package com.akash.fixmyhome.service;

import java.util.List;
import com.akash.fixmyhome.model.HomeService;

public interface HomeServiceService {

    HomeService addService(HomeService service);

    List<HomeService> getAllServices();

    HomeService getServiceById(int id);

    HomeService updateService(int id, HomeService service);

    void deleteService(int id);

}
