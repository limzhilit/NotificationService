package ie.atu.notificationservice.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Notification {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long notificationId;

  private Long reservationId;

  @NotBlank(message = "equipmentTag is required")
  private String equipmentTag;

  @NotBlank(message = "studentEmail is required")
  @Email(message = "studentEmail must be a valid email address")
  private String studentEmail;

  private LocalDate notificationDate;

  private boolean notificationStatus;

}
