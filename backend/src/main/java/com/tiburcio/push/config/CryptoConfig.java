package com.tiburcio.push.config;

import java.security.Security;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;

@Configuration
public class CryptoConfig {

  @PostConstruct
  public void registerBC() {
    if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
      // mejor insertarlo al principio para evitar que elija SunEC
      Security.insertProviderAt(new BouncyCastleProvider(), 1);
    }
  }
}
