package ie.atu.notificationservice.controller;


import ie.atu.notificationservice.model.Notification;
import ie.atu.notificationservice.model.Reservation;
import ie.atu.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

  private final NotificationService notificationService;

  @GetMapping("/{id}")
  public ResponseEntity<Notification> getById(@PathVariable Long id) {
    return ResponseEntity.ok(notificationService.createNotification(id));
  }

  @GetMapping
  public ResponseEntity<List<Notification>> getAll() {
    return ResponseEntity.ok(notificationService.getAllReservations());
  }

}
