package cl.app.model.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class ProductDTO {

    @JsonProperty("product_id")
    private Long id;
    @JsonProperty("product_name")
    private String name;

}
