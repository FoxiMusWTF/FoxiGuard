package wtf.foximus.FoxiGuard.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import wtf.foximus.FoxiGuard.model.Product;
import wtf.foximus.FoxiGuard.model.Subscription;
import wtf.foximus.FoxiGuard.model.User;

import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

    Optional<Subscription> findByUserAndProduct(User user, Product product);

}
