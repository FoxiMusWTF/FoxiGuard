package wtf.foximus.foxiguard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import wtf.foximus.foxiguard.model.Product;
import wtf.foximus.foxiguard.model.Subscription;
import wtf.foximus.foxiguard.model.User;

import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    Optional<Subscription> findByUserAndProduct(User user, Product product);

}
