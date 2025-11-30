package com.tiburcio.push.services;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;

import org.apache.http.HttpResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.tiburcio.push.entities.PushSubscription;
import com.tiburcio.push.repository.PushSubscriptionRepository;

import nl.martijndwars.webpush.Notification;
import nl.martijndwars.webpush.PushService;
import nl.martijndwars.webpush.Utils;

@Service
public class PushSender {

  private final PushService pushService;
  private final PushSubscriptionRepository repo;
  private final PushSubscriptionService subService;

  public PushSender(
      @Value("${vapid.public.key}") String publicKey,
      @Value("${vapid.private.key}") String privateKey,
      @Value("${vapid.subject}") String subject,
      PushSubscriptionRepository repo,
      PushSubscriptionService subService
  ) throws GeneralSecurityException {
    this.repo = repo;
    this.subService = subService;

    this.pushService = new PushService();
    this.pushService.setPublicKey(Utils.loadPublicKey(publicKey));
    this.pushService.setPrivateKey(Utils.loadPrivateKey(privateKey));
    this.pushService.setSubject(subject);
  }

  public void broadcastJson(String jsonPayload) {
    for (PushSubscription s : repo.findAll()) {
      try {
        Notification notification = new Notification(
            s.getEndpoint(),
            s.getP256dh(),
            s.getAuth(),
            jsonPayload.getBytes(StandardCharsets.UTF_8)
        );
        HttpResponse resp = pushService.send(notification);
        int code = resp.getStatusLine().getStatusCode();

        if (code == 404 || code == 410) {
          repo.deleteByEndpoint(s.getEndpoint());
        } else if (code >= 200 && code < 300) {
          subService.markSuccess(s);
        } else {
          subService.markGone(s.getEndpoint());
        }
      } catch (Exception e) {
        subService.markGone(s.getEndpoint());
      }
    }
  }
}
