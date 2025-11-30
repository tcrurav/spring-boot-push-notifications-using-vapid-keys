package com.tiburcio.push.dto;

public class SubscriptionWithNameDTO {
	private String subscriptionName; // This should be substituted by user auth
	private SubscriptionDTO subscription;
	
	public String getSubscriptionName() {
		return subscriptionName;
	}
	public void setSubscriptionName(String subscriptionName) {
		this.subscriptionName = subscriptionName;
	}
	public SubscriptionDTO getSubscription() {
		return subscription;
	}
	public void setSubscriptionDTO(SubscriptionDTO subscription) {
		this.subscription = subscription;
	}
	
}
