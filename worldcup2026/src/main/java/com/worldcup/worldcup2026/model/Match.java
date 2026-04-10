package com.worldcup.worldcup2026.model;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDateTime;

@Entity
@Table(name = "matches")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Long id;

    private String groupName;   // Ex: "Grupo A"
    private String homeTeam;    // Time da casa
    private String awayTeam;    // Time visitante
    private String homeFlag;    // Emoji da bandeira 🇧🇷
    private String awayFlag;

    private Integer homeScore;  // Placar da casa
    private Integer awayScore;  // Placar visitante

    private LocalDateTime matchDate; // Data e hora do jogo
    private String stadium;
    private String city;

    @Enumerated(EnumType.STRING)
    private Stage stage;        // Fase do torneio

    @Enumerated(EnumType.STRING)
    private MatchStatus status; // Status do jogo

    private Integer matchNumber; // Número do jogo (1 a 104)

    public enum Stage {
        GROUP, R32, R16, QF, SF, THIRD_PLACE, FINAL
    }

    public enum MatchStatus {
        SCHEDULED, LIVE, FINISHED
    }
}

