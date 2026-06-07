package ra.edu.Bai2.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ArtworkDTO {
    private Long id;
    private String title;
    private String description;
    private Boolean published;
    private Long ownerId;
    private String ownerUsername;
}
