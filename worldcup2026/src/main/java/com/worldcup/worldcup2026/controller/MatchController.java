package com.worldcup.worldcup2026.controller;

import com.worldcup.worldcup2026.model.Match;
import com.worldcup.worldcup2026.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "http://localhost:4200")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @GetMapping
    public List<Match> getAllMatches() {
        return matchService.getAllMatches();
    }

    @GetMapping("/group/{groupName}")
    public List<Match> getByGroup(@PathVariable String groupName) {
        return matchService.getMatchesByGroup(groupName);
    }

    @GetMapping("/stage/{stage}")
    public List<Match> getByStage(@PathVariable String stage) {
        Match.Stage stageEnum = Match.Stage.valueOf(stage.toUpperCase());
        return matchService.getMatchesByStage(stageEnum);
    }

    @GetMapping("/grouped")
    public Map<String, List<Match>> getGrouped() {
        return matchService.getGroupStageGrouped();
    }

    @PutMapping("/{id}/score")
    public ResponseEntity<Match> updateScore(
            @PathVariable Long id,
            @RequestParam Integer homeScore,
            @RequestParam Integer awayScore,
            @RequestParam String status) {
        return ResponseEntity.ok(
                matchService.updateScore(id, homeScore, awayScore, status)
        );
    }
}