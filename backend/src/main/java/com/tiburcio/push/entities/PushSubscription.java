package com.tiburcio.push.entities;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PushSubscription {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String endpoint;
	private String p256dh;
	private String auth;
	private String status; // e.g. "ACTIVE", "GONE"
	private String user; // You should link it to your authenticated user
	private Instant lastSuccessAt;
	private Instant lastFailureAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEndpoint() {
		return endpoint;
	}

	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}

	public String getP256dh() {
		return p256dh;
	}

	public void setP256dh(String p256dh) {
		this.p256dh = p256dh;
	}

	public String getAuth() {
		return auth;
	}

	public void setAuth(String auth) {
		this.auth = auth;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public Instant getLastSuccessAt() {
		return lastSuccessAt;
	}

	public void setLastSuccessAt(Instant lastSuccessAt) {
		this.lastSuccessAt = lastSuccessAt;
	}

	public Instant getLastFailureAt() {
		return lastFailureAt;
	}

	public void setLastFailureAt(Instant lastFailureAt) {
		this.lastFailureAt = lastFailureAt;
	}

	public PushSubscription(String endpoint, String p256dh, String auth, String status, String user) {
		super();
		this.endpoint = endpoint;
		this.p256dh = p256dh;
		this.auth = auth;
		this.status = status;
		this.user = user;
	}

	public PushSubscription() {
		super();
	}

}
