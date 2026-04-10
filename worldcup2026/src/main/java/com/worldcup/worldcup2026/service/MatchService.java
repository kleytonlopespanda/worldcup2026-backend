package com.worldcup.worldcup2026.service;

import com.worldcup.worldcup2026.model.Match;
import com.worldcup.worldcup2026.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;

    // Retorna todos os jogos ordenados por data
    public List<Match> getAllMatches() {
        return matchRepository.findAllByOrderByMatchDate();
    }

    // Retorna jogos de um grupo específico
    public List<Match> getMatchesByGroup(String groupName) {
        return matchRepository.findByGroupNameOrderByMatchNumber(groupName);
    }

    // Retorna jogos por fase
    public List<Match> getMatchesByStage(Match.Stage stage) {
        return matchRepository.findByStageOrderByMatchNumber(stage);
    }

    // Retorna fase de grupos agrupada por nome do grupo
    public Map<String, List<Match>> getGroupStageGrouped() {
        List<Match> groupMatches = matchRepository
                .findByStageOrderByMatchNumber(Match.Stage.GROUP);
        return groupMatches.stream()
                .collect(Collectors.groupingBy(Match::getGroupName));
    }

    // Atualiza o placar de um jogo
    public Match updateScore(Long id, Integer homeScore, Integer awayScore, String status) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found"));

        match.setHomeScore(homeScore);
        match.setAwayScore(awayScore);
        match.setStatus(Match.MatchStatus.valueOf(status.toUpperCase()));

        return matchRepository.save(match);
    }
}