package com.tiburcio.push.services;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.concurrent.ExecutionException;

import org.apache.http.HttpResponse;
import org.jose4j.lang.JoseException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import nl.martijndwars.webpush.Notification;
import nl.martijndwars.webpush.PushService;
import nl.martijndwars.webpush.Utils;

@Service
public class PushServiceApp {
	private final PushService pushService;

	public PushServiceApp(@Value("${vapid.public.key}") String publicKey,
			@Value("${vapid.private.key}") String privateKey, @Value("${vapid.subject}") String subject 
	) throws GeneralSecurityException {
		this.pushService = new PushService();
		pushService.setPublicKey(Utils.loadPublicKey(publicKey));
		pushService.setPrivateKey(Utils.loadPrivateKey(privateKey));
		pushService.setSubject(subject);
	}

	public HttpResponse send(String endpoint, String p256dh, String auth, String jsonPayload) throws GeneralSecurityException, IOException, JoseException, ExecutionException, InterruptedException  {

		Notification notification = new Notification(endpoint, p256dh, auth, jsonPayload.getBytes());

		return pushService.send(notification);
	}
}
