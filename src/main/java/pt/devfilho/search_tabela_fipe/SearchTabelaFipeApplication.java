package pt.devfilho.search_tabela_fipe;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import pt.devfilho.search_tabela_fipe.main.Main;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
public class SearchTabelaFipeApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SearchTabelaFipeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Main main = new Main();
		main.showMenu();

	}
}
