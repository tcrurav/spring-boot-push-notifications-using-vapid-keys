package com.tiburcio.push.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.tiburcio.push.entities.PushSubscription;

public interface PushSubscriptionRepository extends CrudRepository<PushSubscription, Long> {
	Optional<PushSubscription> findByEndpoint(String endpoint);

	boolean existsByEndpoint(String endpoint);

	long deleteByEndpoint(String endpoint);

	List<PushSubscription> findAllByUser(String user);
}
