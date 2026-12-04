package ma.emsi.banque;

import ma.emsi.banque.entity.Compte;
import ma.emsi.banque.entity.TypeCompte;
import ma.emsi.banque.repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

@SpringBootApplication
public class MsBanqueApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsBanqueApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            if (compteRepository.count() == 0) {
                compteRepository.save(new Compte(null, 7500.00, today(), TypeCompte.EPARGNE));
                compteRepository.save(new Compte(null, 1250.50, today(), TypeCompte.COURANT));
                compteRepository.save(new Compte(null, 4200.75, today(), TypeCompte.EPARGNE));
                compteRepository.save(new Compte(null, 310.00, today(), TypeCompte.COURANT));
            }
            System.out.println("[SEED] Comptes en base :");
            compteRepository.findAll().forEach(c -> System.out.println("   " + c));
        };
    }

    private static Date today() {
        return Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
    }
}
