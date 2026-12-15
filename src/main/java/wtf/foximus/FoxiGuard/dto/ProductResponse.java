package wtf.foximus.foxiguard.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponse {
    private Long id;
    private String name;
    private String apiSecret;
    private boolean active;


}
