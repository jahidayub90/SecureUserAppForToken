package secureUserApp.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import secureUserApp.Entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUsername(String username);


}
