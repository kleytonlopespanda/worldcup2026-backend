package com.worldcup.worldcup2026.config;


import com.worldcup.worldcup2026.model.Match;
import com.worldcup.worldcup2026.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final MatchRepository matchRepository;

    @Override
    public void run(String... args) {
        if (matchRepository.count() > 0) return;

        List<Match> matches = List.of(

                // ── GRUPO A ──────────────────────────────
                Match.builder().matchNumber(1).groupName("Grupo A").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("México").homeFlag("🇲🇽").awayTeam("África do Sul").awayFlag("🇿🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 11, 15, 0))
                        .stadium("Estádio Azteca").city("Cidade do México").build(),

                Match.builder().matchNumber(2).groupName("Grupo A").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Coreia do Sul").homeFlag("🇰🇷").awayTeam("Tchéquia").awayFlag("🇨🇿")
                        .matchDate(LocalDateTime.of(2026, 6, 11, 22, 0))
                        .stadium("Estádio Akron").city("Zapopan").build(),

                Match.builder().matchNumber(25).groupName("Grupo A").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Tchéquia").homeFlag("🇨🇿").awayTeam("África do Sul").awayFlag("🇿🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 18, 12, 0))
                        .stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                Match.builder().matchNumber(28).groupName("Grupo A").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("México").homeFlag("🇲🇽").awayTeam("Coreia do Sul").awayFlag("🇰🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 18, 21, 0))
                        .stadium("Estádio Akron").city("Zapopan").build(),

                Match.builder().matchNumber(53).groupName("Grupo A").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Tchéquia").homeFlag("🇨🇿").awayTeam("México").awayFlag("🇲🇽")
                        .matchDate(LocalDateTime.of(2026, 6, 24, 21, 0))
                        .stadium("Estádio Azteca").city("Cidade do México").build(),

                Match.builder().matchNumber(54).groupName("Grupo A").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("África do Sul").homeFlag("🇿🇦").awayTeam("Coreia do Sul").awayFlag("🇰🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 24, 21, 0))
                        .stadium("Estádio BBVA").city("Monterrey").build(),

                // ── GRUPO B ──────────────────────────────
                Match.builder().matchNumber(3).groupName("Grupo B").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Canadá").homeFlag("🇨🇦").awayTeam("Bósnia e Herzegovina").awayFlag("🇧🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 12, 15, 0))
                        .stadium("BMO Field").city("Toronto").build(),

                Match.builder().matchNumber(6).groupName("Grupo B").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Qatar").homeFlag("🇶🇦").awayTeam("Suíça").awayFlag("🇨🇭")
                        .matchDate(LocalDateTime.of(2026, 6, 13, 15, 0))
                        .stadium("Levi's Stadium").city("Santa Clara").build(),

                Match.builder().matchNumber(26).groupName("Grupo B").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Suíça").homeFlag("🇨🇭").awayTeam("Bósnia e Herzegovina").awayFlag("🇧🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 18, 15, 0))
                        .stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(27).groupName("Grupo B").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Canadá").homeFlag("🇨🇦").awayTeam("Qatar").awayFlag("🇶🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 18, 18, 0))
                        .stadium("BC Place").city("Vancouver").build(),

                Match.builder().matchNumber(49).groupName("Grupo B").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Suíça").homeFlag("🇨🇭").awayTeam("Canadá").awayFlag("🇨🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 24, 15, 0))
                        .stadium("BC Place").city("Vancouver").build(),

                Match.builder().matchNumber(50).groupName("Grupo B").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Bósnia e Herzegovina").homeFlag("🇧🇦").awayTeam("Qatar").awayFlag("🇶🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 24, 15, 0))
                        .stadium("Lumen Field").city("Seattle").build(),

                // ── GRUPO C ──────────────────────────────
                Match.builder().matchNumber(7).groupName("Grupo C").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Brasil").homeFlag("🇧🇷").awayTeam("Marrocos").awayFlag("🇲🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 13, 18, 0))
                        .stadium("MetLife Stadium").city("East Rutherford").build(),

                Match.builder().matchNumber(8).groupName("Grupo C").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Haiti").homeFlag("🇭🇹").awayTeam("Escócia").awayFlag("🏴󠁧󠁢󠁳󠁣󠁴󠁿")
                        .matchDate(LocalDateTime.of(2026, 6, 13, 21, 0))
                        .stadium("Gillette Stadium").city("Foxborough").build(),

                Match.builder().matchNumber(31).groupName("Grupo C").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Escócia").homeFlag("🏴󠁧󠁢󠁳󠁣󠁴󠁿").awayTeam("Marrocos").awayFlag("🇲🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 19, 18, 0))
                        .stadium("Gillette Stadium").city("Foxborough").build(),

                Match.builder().matchNumber(32).groupName("Grupo C").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Brasil").homeFlag("🇧🇷").awayTeam("Haiti").awayFlag("🇭🇹")
                        .matchDate(LocalDateTime.of(2026, 6, 19, 21, 0))
                        .stadium("Lincoln Financial Field").city("Filadélfia").build(),

                Match.builder().matchNumber(51).groupName("Grupo C").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Escócia").homeFlag("🏴󠁧󠁢󠁳󠁣󠁴󠁿").awayTeam("Brasil").awayFlag("🇧🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 24, 18, 0))
                        .stadium("Hard Rock Stadium").city("Miami Gardens").build(),

                Match.builder().matchNumber(52).groupName("Grupo C").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Marrocos").homeFlag("🇲🇦").awayTeam("Haiti").awayFlag("🇭🇹")
                        .matchDate(LocalDateTime.of(2026, 6, 24, 18, 0))
                        .stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                // ── GRUPO D ──────────────────────────────
                Match.builder().matchNumber(4).groupName("Grupo D").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("EUA").homeFlag("🇺🇸").awayTeam("Paraguai").awayFlag("🇵🇾")
                        .matchDate(LocalDateTime.of(2026, 6, 12, 21, 0))
                        .stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(5).groupName("Grupo D").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Austrália").homeFlag("🇦🇺").awayTeam("Turquia").awayFlag("🇹🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 13, 0, 0))
                        .stadium("BC Place").city("Vancouver").build(),

                Match.builder().matchNumber(29).groupName("Grupo D").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Turquia").homeFlag("🇹🇷").awayTeam("Paraguai").awayFlag("🇵🇾")
                        .matchDate(LocalDateTime.of(2026, 6, 19, 0, 0))
                        .stadium("Levi's Stadium").city("Santa Clara").build(),

                Match.builder().matchNumber(30).groupName("Grupo D").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("EUA").homeFlag("🇺🇸").awayTeam("Austrália").awayFlag("🇦🇺")
                        .matchDate(LocalDateTime.of(2026, 6, 19, 15, 0))
                        .stadium("Lumen Field").city("Seattle").build(),

                Match.builder().matchNumber(59).groupName("Grupo D").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Turquia").homeFlag("🇹🇷").awayTeam("EUA").awayFlag("🇺🇸")
                        .matchDate(LocalDateTime.of(2026, 6, 25, 22, 0))
                        .stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(60).groupName("Grupo D").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Paraguai").homeFlag("🇵🇾").awayTeam("Austrália").awayFlag("🇦🇺")
                        .matchDate(LocalDateTime.of(2026, 6, 25, 22, 0))
                        .stadium("Levi's Stadium").city("Santa Clara").build(),

                // ── GRUPO E ──────────────────────────────
                Match.builder().matchNumber(9).groupName("Grupo E").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Alemanha").homeFlag("🇩🇪").awayTeam("Curaçao").awayFlag("🇨🇼")
                        .matchDate(LocalDateTime.of(2026, 6, 14, 13, 0))
                        .stadium("NRG Stadium").city("Houston").build(),

                Match.builder().matchNumber(11).groupName("Grupo E").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Costa do Marfim").homeFlag("🇨🇮").awayTeam("Equador").awayFlag("🇪🇨")
                        .matchDate(LocalDateTime.of(2026, 6, 14, 19, 0))
                        .stadium("Lincoln Financial Field").city("Filadélfia").build(),

                Match.builder().matchNumber(35).groupName("Grupo E").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Alemanha").homeFlag("🇩🇪").awayTeam("Costa do Marfim").awayFlag("🇨🇮")
                        .matchDate(LocalDateTime.of(2026, 6, 20, 16, 0))
                        .stadium("BMO Field").city("Toronto").build(),

                Match.builder().matchNumber(36).groupName("Grupo E").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Equador").homeFlag("🇪🇨").awayTeam("Curaçao").awayFlag("🇨🇼")
                        .matchDate(LocalDateTime.of(2026, 6, 20, 20, 0))
                        .stadium("Arrowhead Stadium").city("Kansas City").build(),

                Match.builder().matchNumber(55).groupName("Grupo E").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Curaçao").homeFlag("🇨🇼").awayTeam("Costa do Marfim").awayFlag("🇨🇮")
                        .matchDate(LocalDateTime.of(2026, 6, 25, 16, 0))
                        .stadium("Lincoln Financial Field").city("Filadélfia").build(),

                Match.builder().matchNumber(56).groupName("Grupo E").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Equador").homeFlag("🇪🇨").awayTeam("Alemanha").awayFlag("🇩🇪")
                        .matchDate(LocalDateTime.of(2026, 6, 25, 16, 0))
                        .stadium("MetLife Stadium").city("East Rutherford").build(),

                // ── GRUPO F ──────────────────────────────
                Match.builder().matchNumber(10).groupName("Grupo F").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Holanda").homeFlag("🇳🇱").awayTeam("Japão").awayFlag("🇯🇵")
                        .matchDate(LocalDateTime.of(2026, 6, 14, 16, 0))
                        .stadium("AT&T Stadium").city("Arlington").build(),

                Match.builder().matchNumber(12).groupName("Grupo F").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Suécia").homeFlag("🇸🇪").awayTeam("Tunísia").awayFlag("🇹🇳")
                        .matchDate(LocalDateTime.of(2026, 6, 14, 22, 0))
                        .stadium("Estádio BBVA").city("Monterrey").build(),

                Match.builder().matchNumber(33).groupName("Grupo F").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Tunísia").homeFlag("🇹🇳").awayTeam("Japão").awayFlag("🇯🇵")
                        .matchDate(LocalDateTime.of(2026, 6, 20, 0, 0))
                        .stadium("Estádio BBVA").city("Monterrey").build(),

                Match.builder().matchNumber(34).groupName("Grupo F").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Holanda").homeFlag("🇳🇱").awayTeam("Suécia").awayFlag("🇸🇪")
                        .matchDate(LocalDateTime.of(2026, 6, 20, 13, 0))
                        .stadium("NRG Stadium").city("Houston").build(),

                Match.builder().matchNumber(57).groupName("Grupo F").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Japão").homeFlag("🇯🇵").awayTeam("Suécia").awayFlag("🇸🇪")
                        .matchDate(LocalDateTime.of(2026, 6, 25, 19, 0))
                        .stadium("AT&T Stadium").city("Arlington").build(),

                Match.builder().matchNumber(58).groupName("Grupo F").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Tunísia").homeFlag("🇹🇳").awayTeam("Holanda").awayFlag("🇳🇱")
                        .matchDate(LocalDateTime.of(2026, 6, 25, 19, 0))
                        .stadium("Arrowhead Stadium").city("Kansas City").build(),

                // ── GRUPO G ──────────────────────────────
                Match.builder().matchNumber(14).groupName("Grupo G").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Bélgica").homeFlag("🇧🇪").awayTeam("Egito").awayFlag("🇪🇬")
                        .matchDate(LocalDateTime.of(2026, 6, 15, 15, 0))
                        .stadium("Lumen Field").city("Seattle").build(),

                Match.builder().matchNumber(16).groupName("Grupo G").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Irã").homeFlag("🇮🇷").awayTeam("Nova Zelândia").awayFlag("🇳🇿")
                        .matchDate(LocalDateTime.of(2026, 6, 15, 21, 0))
                        .stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(38).groupName("Grupo G").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Bélgica").homeFlag("🇧🇪").awayTeam("Irã").awayFlag("🇮🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 21, 15, 0))
                        .stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(40).groupName("Grupo G").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Nova Zelândia").homeFlag("🇳🇿").awayTeam("Egito").awayFlag("🇪🇬")
                        .matchDate(LocalDateTime.of(2026, 6, 21, 21, 0))
                        .stadium("BC Place").city("Vancouver").build(),

                Match.builder().matchNumber(65).groupName("Grupo G").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Egito").homeFlag("🇪🇬").awayTeam("Irã").awayFlag("🇮🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 26, 23, 0))
                        .stadium("Lumen Field").city("Seattle").build(),

                Match.builder().matchNumber(66).groupName("Grupo G").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Nova Zelândia").homeFlag("🇳🇿").awayTeam("Bélgica").awayFlag("🇧🇪")
                        .matchDate(LocalDateTime.of(2026, 6, 26, 23, 0))
                        .stadium("BC Place").city("Vancouver").build(),

                // ── GRUPO H ──────────────────────────────
                Match.builder().matchNumber(13).groupName("Grupo H").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Espanha").homeFlag("🇪🇸").awayTeam("Cabo Verde").awayFlag("🇨🇻")
                        .matchDate(LocalDateTime.of(2026, 6, 15, 12, 0))
                        .stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                Match.builder().matchNumber(15).groupName("Grupo H").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Arábia Saudita").homeFlag("🇸🇦").awayTeam("Uruguai").awayFlag("🇺🇾")
                        .matchDate(LocalDateTime.of(2026, 6, 15, 18, 0))
                        .stadium("Hard Rock Stadium").city("Miami Gardens").build(),

                Match.builder().matchNumber(37).groupName("Grupo H").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Espanha").homeFlag("🇪🇸").awayTeam("Arábia Saudita").awayFlag("🇸🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 21, 12, 0))
                        .stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                Match.builder().matchNumber(39).groupName("Grupo H").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Uruguai").homeFlag("🇺🇾").awayTeam("Cabo Verde").awayFlag("🇨🇻")
                        .matchDate(LocalDateTime.of(2026, 6, 21, 18, 0))
                        .stadium("Hard Rock Stadium").city("Miami Gardens").build(),

                Match.builder().matchNumber(63).groupName("Grupo H").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Cabo Verde").homeFlag("🇨🇻").awayTeam("Arábia Saudita").awayFlag("🇸🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 26, 20, 0))
                        .stadium("NRG Stadium").city("Houston").build(),

                Match.builder().matchNumber(64).groupName("Grupo H").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Uruguai").homeFlag("🇺🇾").awayTeam("Espanha").awayFlag("🇪🇸")
                        .matchDate(LocalDateTime.of(2026, 6, 26, 20, 0))
                        .stadium("Estádio Akron").city("Zapopan").build(),

                // ── GRUPO I ──────────────────────────────
                Match.builder().matchNumber(17).groupName("Grupo I").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("França").homeFlag("🇫🇷").awayTeam("Senegal").awayFlag("🇸🇳")
                        .matchDate(LocalDateTime.of(2026, 6, 16, 15, 0))
                        .stadium("MetLife Stadium").city("East Rutherford").build(),

                Match.builder().matchNumber(18).groupName("Grupo I").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Iraque").homeFlag("🇮🇶").awayTeam("Noruega").awayFlag("🇳🇴")
                        .matchDate(LocalDateTime.of(2026, 6, 16, 18, 0))
                        .stadium("Gillette Stadium").city("Foxborough").build(),

                Match.builder().matchNumber(42).groupName("Grupo I").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("França").homeFlag("🇫🇷").awayTeam("Iraque").awayFlag("🇮🇶")
                        .matchDate(LocalDateTime.of(2026, 6, 22, 17, 0))
                        .stadium("Lincoln Financial Field").city("Filadélfia").build(),

                Match.builder().matchNumber(43).groupName("Grupo I").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Noruega").homeFlag("🇳🇴").awayTeam("Senegal").awayFlag("🇸🇳")
                        .matchDate(LocalDateTime.of(2026, 6, 22, 20, 0))
                        .stadium("MetLife Stadium").city("East Rutherford").build(),

                Match.builder().matchNumber(61).groupName("Grupo I").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Noruega").homeFlag("🇳🇴").awayTeam("França").awayFlag("🇫🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 26, 15, 0))
                        .stadium("Gillette Stadium").city("Foxborough").build(),

                Match.builder().matchNumber(62).groupName("Grupo I").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Senegal").homeFlag("🇸🇳").awayTeam("Iraque").awayFlag("🇮🇶")
                        .matchDate(LocalDateTime.of(2026, 6, 26, 15, 0))
                        .stadium("BMO Field").city("Toronto").build(),

                // ── GRUPO J ──────────────────────────────
                Match.builder().matchNumber(19).groupName("Grupo J").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Argentina").homeFlag("🇦🇷").awayTeam("Argélia").awayFlag("🇩🇿")
                        .matchDate(LocalDateTime.of(2026, 6, 16, 21, 0))
                        .stadium("Arrowhead Stadium").city("Kansas City").build(),

                Match.builder().matchNumber(20).groupName("Grupo J").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Áustria").homeFlag("🇦🇹").awayTeam("Jordânia").awayFlag("🇯🇴")
                        .matchDate(LocalDateTime.of(2026, 6, 17, 0, 0))
                        .stadium("Levi's Stadium").city("Santa Clara").build(),

                Match.builder().matchNumber(41).groupName("Grupo J").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Argentina").homeFlag("🇦🇷").awayTeam("Áustria").awayFlag("🇦🇹")
                        .matchDate(LocalDateTime.of(2026, 6, 22, 13, 0))
                        .stadium("AT&T Stadium").city("Arlington").build(),

                Match.builder().matchNumber(44).groupName("Grupo J").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Jordânia").homeFlag("🇯🇴").awayTeam("Argélia").awayFlag("🇩🇿")
                        .matchDate(LocalDateTime.of(2026, 6, 22, 23, 0))
                        .stadium("Levi's Stadium").city("Santa Clara").build(),

                Match.builder().matchNumber(71).groupName("Grupo J").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Argélia").homeFlag("🇩🇿").awayTeam("Áustria").awayFlag("🇦🇹")
                        .matchDate(LocalDateTime.of(2026, 6, 27, 22, 0))
                        .stadium("Arrowhead Stadium").city("Kansas City").build(),

                Match.builder().matchNumber(72).groupName("Grupo J").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Jordânia").homeFlag("🇯🇴").awayTeam("Argentina").awayFlag("🇦🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 27, 22, 0))
                        .stadium("AT&T Stadium").city("Arlington").build(),

                // ── GRUPO K ──────────────────────────────
                Match.builder().matchNumber(21).groupName("Grupo K").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Portugal").homeFlag("🇵🇹").awayTeam("Rep. Democrática do Congo").awayFlag("🇨🇩")
                        .matchDate(LocalDateTime.of(2026, 6, 17, 13, 0))
                        .stadium("NRG Stadium").city("Houston").build(),

                Match.builder().matchNumber(24).groupName("Grupo K").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Uzbequistão").homeFlag("🇺🇿").awayTeam("Colômbia").awayFlag("🇨🇴")
                        .matchDate(LocalDateTime.of(2026, 6, 17, 22, 0))
                        .stadium("Estádio Azteca").city("Cidade do México").build(),

                Match.builder().matchNumber(45).groupName("Grupo K").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Portugal").homeFlag("🇵🇹").awayTeam("Uzbequistão").awayFlag("🇺🇿")
                        .matchDate(LocalDateTime.of(2026, 6, 23, 13, 0))
                        .stadium("NRG Stadium").city("Houston").build(),

                Match.builder().matchNumber(48).groupName("Grupo K").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Colômbia").homeFlag("🇨🇴").awayTeam("Rep. Democrática do Congo").awayFlag("🇨🇩")
                        .matchDate(LocalDateTime.of(2026, 6, 23, 22, 0))
                        .stadium("Estádio Akron").city("Zapopan").build(),

                Match.builder().matchNumber(69).groupName("Grupo K").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Colômbia").homeFlag("🇨🇴").awayTeam("Portugal").awayFlag("🇵🇹")
                        .matchDate(LocalDateTime.of(2026, 6, 27, 19, 30))
                        .stadium("Hard Rock Stadium").city("Miami Gardens").build(),

                Match.builder().matchNumber(70).groupName("Grupo K").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Rep. Democrática do Congo").homeFlag("🇨🇩").awayTeam("Uzbequistão").awayFlag("🇺🇿")
                        .matchDate(LocalDateTime.of(2026, 6, 27, 19, 30))
                        .stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                // ── GRUPO L ──────────────────────────────
                Match.builder().matchNumber(22).groupName("Grupo L").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Inglaterra").homeFlag("🏴󠁧󠁢󠁥󠁮󠁧󠁿").awayTeam("Croácia").awayFlag("🇭🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 17, 16, 0))
                        .stadium("AT&T Stadium").city("Arlington").build(),

                Match.builder().matchNumber(23).groupName("Grupo L").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Gana").homeFlag("🇬🇭").awayTeam("Panamá").awayFlag("🇵🇦")
                        .matchDate(LocalDateTime.of(2026, 6, 17, 19, 0))
                        .stadium("BMO Field").city("Toronto").build(),

                Match.builder().matchNumber(46).groupName("Grupo L").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Inglaterra").homeFlag("🏴󠁧󠁢󠁥󠁮󠁧󠁿").awayTeam("Gana").awayFlag("🇬🇭")
                        .matchDate(LocalDateTime.of(2026, 6, 23, 16, 0))
                        .stadium("Gillette Stadium").city("Foxborough").build(),

                Match.builder().matchNumber(47).groupName("Grupo L").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Panamá").homeFlag("🇵🇦").awayTeam("Croácia").awayFlag("🇭🇷")
                        .matchDate(LocalDateTime.of(2026, 6, 23, 19, 0))
                        .stadium("BMO Field").city("Toronto").build(),

                Match.builder().matchNumber(67).groupName("Grupo L").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Panamá").homeFlag("🇵🇦").awayTeam("Inglaterra").awayFlag("🏴󠁧󠁢󠁥󠁮󠁧󠁿")
                        .matchDate(LocalDateTime.of(2026, 6, 27, 17, 0))
                        .stadium("MetLife Stadium").city("East Rutherford").build(),

                Match.builder().matchNumber(68).groupName("Grupo L").stage(Match.Stage.GROUP).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Croácia").homeFlag("🇭🇷").awayTeam("Gana").awayFlag("🇬🇭")
                        .matchDate(LocalDateTime.of(2026, 6, 27, 17, 0))
                        .stadium("Lincoln Financial Field").city("Filadélfia").build(),

                // ── FASE DE 32 ────────────────────────────
                Match.builder().matchNumber(73).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("2º Grupo A").homeFlag("🏳").awayTeam("2º Grupo B").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 6, 28, 15, 0)).stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(74).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo C").homeFlag("🏳").awayTeam("2º Grupo F").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 6, 29, 13, 0)).stadium("NRG Stadium").city("Houston").build(),

                Match.builder().matchNumber(75).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo E").homeFlag("🏳").awayTeam("Melhor 3º A/B/C/D/F").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 6, 29, 16, 30)).stadium("Gillette Stadium").city("Foxborough").build(),

                Match.builder().matchNumber(76).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo F").homeFlag("🏳").awayTeam("2º Grupo C").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 6, 29, 21, 0)).stadium("Estádio BBVA").city("Monterrey").build(),

                Match.builder().matchNumber(77).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo I").homeFlag("🏳").awayTeam("Melhor 3º C/D/F/G/H").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 6, 30, 17, 0)).stadium("MetLife Stadium").city("East Rutherford").build(),

                Match.builder().matchNumber(78).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("2º Grupo E").homeFlag("🏳").awayTeam("2º Grupo I").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 6, 30, 13, 0)).stadium("AT&T Stadium").city("Arlington").build(),

                Match.builder().matchNumber(79).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo A").homeFlag("🏳").awayTeam("Melhor 3º C/E/F/H/I").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 6, 30, 21, 0)).stadium("Estádio Azteca").city("Cidade do México").build(),

                Match.builder().matchNumber(80).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo L").homeFlag("🏳").awayTeam("Melhor 3º E/H/I/J/K").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 1, 12, 0)).stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                Match.builder().matchNumber(81).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo D").homeFlag("🏳").awayTeam("Melhor 3º B/E/F/I/J").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 1, 20, 0)).stadium("Levi's Stadium").city("Santa Clara").build(),

                Match.builder().matchNumber(82).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo G").homeFlag("🏳").awayTeam("Melhor 3º A/E/H/I/J").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 1, 16, 0)).stadium("Lumen Field").city("Seattle").build(),

                Match.builder().matchNumber(83).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("2º Grupo K").homeFlag("🏳").awayTeam("2º Grupo L").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 2, 19, 0)).stadium("BMO Field").city("Toronto").build(),

                Match.builder().matchNumber(84).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo H").homeFlag("🏳").awayTeam("2º Grupo J").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 2, 15, 0)).stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(85).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo B").homeFlag("🏳").awayTeam("Melhor 3º E/F/G/I/J").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 2, 23, 0)).stadium("BC Place").city("Vancouver").build(),

                Match.builder().matchNumber(86).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo J").homeFlag("🏳").awayTeam("2º Grupo H").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 3, 18, 0)).stadium("Hard Rock Stadium").city("Miami Gardens").build(),

                Match.builder().matchNumber(87).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("1º Grupo K").homeFlag("🏳").awayTeam("Melhor 3º D/E/I/J/L").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 3, 21, 30)).stadium("Arrowhead Stadium").city("Kansas City").build(),

                Match.builder().matchNumber(88).groupName("Fase de 32").stage(Match.Stage.R32).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("2º Grupo D").homeFlag("🏳").awayTeam("2º Grupo G").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 3, 14, 0)).stadium("AT&T Stadium").city("Arlington").build(),

                // ── OITAVAS DE FINAL ──────────────────────
                Match.builder().matchNumber(89).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 74").homeFlag("🏳").awayTeam("Venc. Jogo 77").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 4, 17, 0)).stadium("Lincoln Financial Field").city("Filadélfia").build(),

                Match.builder().matchNumber(90).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 73").homeFlag("🏳").awayTeam("Venc. Jogo 75").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 4, 13, 0)).stadium("NRG Stadium").city("Houston").build(),

                Match.builder().matchNumber(91).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 76").homeFlag("🏳").awayTeam("Venc. Jogo 78").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 5, 16, 0)).stadium("MetLife Stadium").city("East Rutherford").build(),

                Match.builder().matchNumber(92).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 79").homeFlag("🏳").awayTeam("Venc. Jogo 80").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 5, 20, 0)).stadium("Estádio Azteca").city("Cidade do México").build(),

                Match.builder().matchNumber(93).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 83").homeFlag("🏳").awayTeam("Venc. Jogo 84").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 6, 15, 0)).stadium("AT&T Stadium").city("Arlington").build(),

                Match.builder().matchNumber(94).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 81").homeFlag("🏳").awayTeam("Venc. Jogo 82").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 6, 20, 0)).stadium("Lumen Field").city("Seattle").build(),

                Match.builder().matchNumber(95).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 86").homeFlag("🏳").awayTeam("Venc. Jogo 88").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 7, 12, 0)).stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                Match.builder().matchNumber(96).groupName("Oitavas de Final").stage(Match.Stage.R16).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 85").homeFlag("🏳").awayTeam("Venc. Jogo 87").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 7, 16, 0)).stadium("BC Place").city("Vancouver").build(),

                // ── QUARTAS DE FINAL ──────────────────────
                Match.builder().matchNumber(97).groupName("Quartas de Final").stage(Match.Stage.QF).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 89").homeFlag("🏳").awayTeam("Venc. Jogo 90").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 9, 16, 0)).stadium("Gillette Stadium").city("Foxborough").build(),

                Match.builder().matchNumber(98).groupName("Quartas de Final").stage(Match.Stage.QF).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 93").homeFlag("🏳").awayTeam("Venc. Jogo 94").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 10, 15, 0)).stadium("SoFi Stadium").city("Inglewood").build(),

                Match.builder().matchNumber(99).groupName("Quartas de Final").stage(Match.Stage.QF).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 91").homeFlag("🏳").awayTeam("Venc. Jogo 92").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 11, 17, 0)).stadium("Hard Rock Stadium").city("Miami Gardens").build(),

                Match.builder().matchNumber(100).groupName("Quartas de Final").stage(Match.Stage.QF).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 95").homeFlag("🏳").awayTeam("Venc. Jogo 96").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 11, 21, 0)).stadium("Arrowhead Stadium").city("Kansas City").build(),

                // ── SEMIFINAIS ────────────────────────────
                Match.builder().matchNumber(101).groupName("Semifinais").stage(Match.Stage.SF).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 97").homeFlag("🏳").awayTeam("Venc. Jogo 98").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 14, 15, 0)).stadium("AT&T Stadium").city("Arlington").build(),

                Match.builder().matchNumber(102).groupName("Semifinais").stage(Match.Stage.SF).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 99").homeFlag("🏳").awayTeam("Venc. Jogo 100").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 15, 15, 0)).stadium("Mercedes-Benz Stadium").city("Atlanta").build(),

                // ── TERCEIRO LUGAR ────────────────────────
                Match.builder().matchNumber(103).groupName("Terceiro Lugar").stage(Match.Stage.THIRD_PLACE).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Perd. Jogo 101").homeFlag("🏳").awayTeam("Perd. Jogo 102").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 18, 17, 0)).stadium("Hard Rock Stadium").city("Miami Gardens").build(),

                // ── FINAL ─────────────────────────────────
                Match.builder().matchNumber(104).groupName("Final").stage(Match.Stage.FINAL).status(Match.MatchStatus.SCHEDULED)
                        .homeTeam("Venc. Jogo 101").homeFlag("🏳").awayTeam("Venc. Jogo 102").awayFlag("🏳")
                        .matchDate(LocalDateTime.of(2026, 7, 19, 15, 0)).stadium("MetLife Stadium").city("East Rutherford").build()
        );

        matchRepository.saveAll(matches);
        System.out.println("✅ " + matches.size() + " jogos carregados com sucesso!");
    }
}
