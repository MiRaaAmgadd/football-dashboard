package com.myproject.football;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * The Waiter/REST API Endpoint: Handles incoming HTTP requests and returns data.
 * The TeamController maps requests to the business logic in the TeamService.
 */
@RestController
@RequestMapping("/api/v1") // Base URL for all API endpoints in this controller
public class TeamController {

    @Autowired
    private TeamService teamService; // Injecting the Service layer

    /**
     * Handles GET requests to /api/v1/teams
     * It allows cross-origin requests from the local HTML file (which runs on a file:// protocol,
     * but we use the host URL for simplicity). Since we run the app on 8080, we set the origin.
     */
    @CrossOrigin(origins = {"*"}) // Use "*" for testing to allow any client to connect
    @GetMapping("/teams")
    public List<Team> getFootballStandings() {
        // Calls the business logic (Chef) to get the sorted list
        return teamService.getStandings();
    }
}

