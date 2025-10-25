package com.myproject.football;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.List;

/**
 * Chef: Sorts teams according to official ranking rules.
 * This (Service) layer contains the business logic and does not deal directly with the web or database.
 */
@Service
public class TeamService {

    @Autowired
    private TeamRepository teamRepository;

    /**
     * Fetches teams and applies ranking rules: 1. Points, 2. Goal Difference, 3. Goals Scored.
     * @return a sorted list of Team objects.
     */
    public List<Team> getStandings() {
        // 1. Fetch all teams from the database (via Repository)
        List<Team> teams = teamRepository.findAll();

        // 2. Define the Comparator to apply the ranking rules
        Comparator<Team> teamComparator = Comparator
                // (a) Primary ranking: Points (descending - highest first)
                .<Team>comparingInt(Team::getPoints)
                .reversed()
                // (b) Secondary ranking: Goal Difference (descending - highest first)
                .thenComparingInt(team -> team.getGoalsFor() - team.getGoalsAgainst())
                .reversed()
                // (c) Third ranking: Goals Scored (descending - most scored first)
                .thenComparingInt(Team::getGoalsFor)
                .reversed()
                // (d) Fourth ranking: Team Name (ascending - tiebreaker)
                .thenComparing(Team::getName);

        // 3. Apply the sorting to the list
        teams.sort(teamComparator);

        return teams;
    }
}