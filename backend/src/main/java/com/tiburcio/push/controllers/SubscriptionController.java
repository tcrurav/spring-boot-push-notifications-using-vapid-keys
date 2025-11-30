package com.tiburcio.push.controllers;

import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tiburcio.push.dto.SubscriptionIdNameDTO;
import com.tiburcio.push.dto.SubscriptionNameNotificationMessageDTO;
import com.tiburcio.push.dto.SubscriptionWithNameDTO;
import com.tiburcio.push.entities.PushSubscription;
import com.tiburcio.push.services.PushSender;
import com.tiburcio.push.services.PushSubscriptionService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {
	
	@Autowired
	private PushSender sender;

	@Autowired
	private PushSubscriptionService service;

	@PostMapping("/subscribe")
	public ResponseEntity<Void> addOrUpdate(@RequestBody SubscriptionWithNameDTO dto) {
		service.upsertFromDto(dto.getSubscription(), dto.getSubscriptionName());
		return ResponseEntity.ok().build();
	}

	@PostMapping("/sendNotificationToSubscriptionName")
	public ResponseEntity<Void> sendNotificationToSubscriptionName(@RequestBody SubscriptionNameNotificationMessageDTO dto) {
		String payload = """
			    {
			      "title": "%s",
			      "description": "%s",
			      "data": { "url": "%s" }
			    }
			    """.formatted(dto.getSubscriptionName(), dto.getNotificationMessage(), "/");
	    sender.broadcastJson(payload);
		return ResponseEntity.ok().build();
	}

	@PostMapping("/deleteByEndpoint")
	public ResponseEntity<Void> delete(@RequestBody Map<String, String> body) {
		String endpoint = body.get("endpoint");
		service.deleteByEndpoint(endpoint);
		return ResponseEntity.noContent().build();
	}

	@GetMapping
	public ArrayList<SubscriptionIdNameDTO> getSubsIdName() {

		Iterable<PushSubscription> allItems = service.listAll();

		return StreamSupport.stream(allItems.spliterator(), false)
				.map(s -> new SubscriptionIdNameDTO(s.getId(), s.getUser()))
				.collect(Collectors.toCollection(ArrayList::new));
	}
}
