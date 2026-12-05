package org.example.ebankservice.model;

import jakarta.persistence.Id;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {
    @Id
    private Long id;
    private String name;
    private String email;
}
