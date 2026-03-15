package SpringDataRest.Spring_data_rest_example.repository;

import SpringDataRest.Spring_data_rest_example.model.Alien;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel ="aliens", path="aliens")
public interface AlienRepo extends JpaRepository<Alien,Integer> {



}
