package dragonsCompendium.dragonsCompendium.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Dragon {
    private Long id;
    private String name;
    private String color;
    private Integer firepower;
    private Double weight;
    private Double height;
    private Boolean isSaddle;
}
