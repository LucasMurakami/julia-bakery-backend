package juliabakery.julia_bakery_backend.model;

import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ProductCategoryDTO {

    private Long id;

    @Size(max = 255)
    private String name;

    @Size(max = 255)
    private String label;

}
