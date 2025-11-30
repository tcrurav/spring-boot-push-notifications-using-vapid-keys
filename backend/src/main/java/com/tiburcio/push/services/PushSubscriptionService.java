package com.tiburcio.push.services;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.Instant;
import java.util.concurrent.ExecutionException;

import org.jose4j.lang.JoseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tiburcio.push.dto.SubscriptionDTO;
import com.tiburcio.push.entities.PushSubscription;
import com.tiburcio.push.repository.PushSubscriptionRepository;

@Service
public class PushSubscriptionService {

	@Autowired
	private PushServiceApp pushServiceApp;

	@Autowired
	private PushSubscriptionRepository repo;

	@Transactional
	public PushSubscription upsertFromDto(SubscriptionDTO dto, String user) {
		final String endpoint = dto.getEndpoint();
		final String p256dh = dto.getKeys().get("p256dh");
		final String auth = dto.getKeys().get("auth");

		return repo.findByEndpoint(endpoint).map(s -> {
			s.setP256dh(p256dh);
			s.setAuth(auth);
			if (user != null)
				s.setUser(user);
			s.setStatus("ACTIVE");
			return s;
		}).orElseGet(() -> {
			PushSubscription s = new PushSubscription();
			s.setEndpoint(endpoint);
			s.setP256dh(p256dh);
			s.setAuth(auth);
			s.setUser(user);
			s.setStatus("ACTIVE");
			return repo.save(s);
		});
	}

	public void send(String user, String message) {
		PushSubscription aux = repo.findAllByUser(user).get(0);

		try {
			pushServiceApp.send(aux.getEndpoint(), aux.getP256dh(), aux.getAuth(), message);
		} catch (GeneralSecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (JoseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Transactional
	public void markSuccess(PushSubscription s) {
		s.setLastSuccessAt(Instant.now());
		s.setStatus("ACTIVE");
	}

	@Transactional
	public void markGone(String endpoint) {
		repo.findByEndpoint(endpoint).ifPresent(s -> {
			s.setLastFailureAt(Instant.now());
			s.setStatus("GONE");
		});
	}

	@Transactional
	public long deleteByEndpoint(String endpoint) {
		return repo.deleteByEndpoint(endpoint);
	}

	public Iterable<PushSubscription> listAll() {
		return repo.findAll();
	}
}
