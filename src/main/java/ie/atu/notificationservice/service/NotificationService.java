package ie.atu.notificationservice.service;

import ie.atu.notificationservice.clients.ReservationClient;
import ie.atu.notificationservice.model.Notification;
import ie.atu.notificationservice.model.Reservation;
import ie.atu.notificationservice.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {
  private final ReservationClient reservationClient;
  private final NotificationRepository notificationRepository;

  public Notification createNotification(Long reservationId) {
    Reservation reservation = reservationClient.getReservation(reservationId);
    Notification notification = new Notification();
    notification.setReservationId(reservationId);
    notification.setEquipmentTag(reservation.getEquipmentTag());
    notification.setStudentEmail(reservation.getStudentEmail());
    notification.setNotificationDate(LocalDate.now());
    notification.setNotificationStatus(Boolean.TRUE);
    notificationRepository.save(notification);
    return notification;

  }

  public List<Notification> getAllReservations() {
    return notificationRepository.findAll();
  }
}
