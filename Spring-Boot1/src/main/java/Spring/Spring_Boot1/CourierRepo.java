package Spring.Spring_Boot1;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface CourierRepo extends JpaRepository<Courier, Integer> {
    
}
