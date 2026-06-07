package btvn.it211_ss20_ex2.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArtworkDTO {

    private Long id;

    private String title;

    private String description;

    private Boolean isPublished;

    private String ownerUsername;
}