package com.myproject.football;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import java.util.Arrays;

@SpringBootApplication
public class FootballDashboardApplication {

	public static void main(String[] args) {
		SpringApplication.run(FootballDashboardApplication.class, args);
	}

	@Bean
	public CommandLineRunner loadData(TeamRepository teamRepository) {
		return (args) -> {
			Team team1 = new Team("Manchester Utd", 25, 10, 5, 5, 25, 10, 35);
			Team team2 = new Team("Liverpool", 24, 11, 4, 3, 22, 9, 37);
			Team team3 = new Team("Chelsea", 24, 8, 8, 4, 18, 12, 32);
			Team team4 = new Team("Arsenal", 25, 7, 7, 6, 15, 15, 28);
			Team team5 = new Team("Tottenham", 24, 7, 6, 7, 14, 18, 27);
			Team team6 = new Team("Newcastle", 25, 6, 5, 8, 12, 21, 23);

			teamRepository.saveAll(Arrays.asList(team1, team2, team3, team4, team5, team6));

			System.out.println("--- Mock Data Loaded Successfully ---");
		};
	}
}
