
package com.akash.fixmyhome.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.akash.fixmyhome.model.HomeService;

public interface HomeServiceRepo extends JpaRepository<HomeService, Integer> {

}
