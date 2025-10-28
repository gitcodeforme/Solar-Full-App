package com.shreesolar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone; // use String for phone numbers
    private String email;

    @Enumerated(EnumType.STRING)
    private LeadSource source; // WEBSITE_VISIT, CALCULATOR, BOOKING, ORDER, CHATBOT

    public enum LeadSource {
        WEBSITE_VISIT,
        CALCULATOR,
        PRICE_COMPARISON,
        BOOKING,
        ORDER,
        CHATBOT
    }
}
