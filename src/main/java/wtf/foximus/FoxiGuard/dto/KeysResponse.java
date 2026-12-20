package wtf.foximus.foxiguard.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class KeysResponse {

    private int durationDays;
    private Long id;
    private boolean used;
    private String activatedByUsername;
    private String keyValue;
    private String productName;
    private LocalDateTime createdAt;

}
