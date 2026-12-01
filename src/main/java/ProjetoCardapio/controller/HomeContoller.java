package ProjetoCardapio.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeContoller {

    @GetMapping({"/", "/login"})
    public String exibirLogin() {
        return "login";
    }

    @GetMapping("/aluno/dashboard")
    @PreAuthorize("hasRole('ALUNO')")
    public String dashboardAluno() {
        return "dashboard-aluno";
    }

    @GetMapping("/nutricionista/dashboard")
    @PreAuthorize("hasRole('NUTRICIONISTA')")
    public String dashboardNutricionista() {
        return "dashboard-nutricionista";
    }

    @GetMapping("/cozinheira/dashboard")
    @PreAuthorize("hasRole('COZINHEIRA')")
    public String dashboardCozinheira() {
        return "dashboard-cozinheira";
    }
}
