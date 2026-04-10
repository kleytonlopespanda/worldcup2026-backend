package com.worldcup.worldcup2026.repository;
import com.worldcup.worldcup2026.model.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {

    // Busca jogos de um grupo, ordenados pelo número do jogo
    List<Match> findByGroupNameOrderByMatchNumber(String groupName);

    // Busca jogos por fase (GROUP, R16, QF, etc.)
    List<Match> findByStageOrderByMatchNumber(Match.Stage stage);

    // Busca todos os jogos ordenados por data
    List<Match> findAllByOrderByMatchDate();
}