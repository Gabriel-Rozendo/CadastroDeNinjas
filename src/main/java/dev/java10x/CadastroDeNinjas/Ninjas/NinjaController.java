package dev.java10x.CadastroDeNinjas.Ninjas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Define que a classe agora é um controlador
@RestController
// Começa a mapear as rotas
@RequestMapping
public class NinjaController {

    // Get - É uma requisição de leitura / consulta -> /boasvindas/mensagem é a rota em si
    // localhost:8080/boasvindas/mensagem
    @GetMapping("/boasVindas/mensagem")
    public String boasVindas() {
        // Isso aparece no navegador - porta 8080 ->
        return "Essa é a minha primeira mensagem nessa rota";
    }
}
