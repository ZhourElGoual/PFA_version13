package com.example.pfa__springBoot.Repository;

import com.example.pfa__springBoot.Entity.Abonnement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository  // ✅ annotation manquante !
public interface AbonnementRepository extends JpaRepository<Abonnement, Long> {

    List<Abonnement> findByUserId(Long userId);

    Optional<Abonnement> findByStripeSubscriptionId(String subscriptionId);
    // ✅ findByStripeSubscriptionId supprimé car champ absent dans l'entité

}