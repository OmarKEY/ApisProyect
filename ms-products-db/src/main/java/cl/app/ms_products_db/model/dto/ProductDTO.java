package cl.app.ms_products_db.model.dto;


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
    @JsonProperty("product_description")
    private String description;
    @JsonProperty("product_price")
    private Long price;
}
