package one.digitalinnovation.gof;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Cadastro de fornecedores com endereco preenchido automaticamente pelo CEP (ViaCEP).
 *
 * Padroes de projeto usados:
 * - Singleton: beans do Spring (@Service, @RestController, repositorios) injetados com @Autowired.
 * - Strategy: o controller depende da interface FornecedorService, nao da implementacao.
 * - Facade: FornecedorServiceImpl esconde o banco (Spring Data JPA) e a API ViaCEP (OpenFeign).
 */
@EnableFeignClients
@SpringBootApplication
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
