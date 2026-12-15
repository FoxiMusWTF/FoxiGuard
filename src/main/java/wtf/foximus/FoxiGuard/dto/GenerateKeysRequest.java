package wtf.foximus.foxiguard.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GenerateKeysRequest {

    private String sponsor;
    private int durationDays;
    private int count;
    private Long productId;

}
