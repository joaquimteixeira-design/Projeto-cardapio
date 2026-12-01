package ProjetoCardapio.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import ProjetoCardapio.model.Papel;
import ProjetoCardapio.model.Usuario;
import ProjetoCardapio.repository.PapelRepository;
import ProjetoCardapio.repository.UsuarioRepository;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository ur;

    @Autowired
    private PapelRepository pr;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/form")
    public String form() {
        return "usuarios/form";
    }

    @PostMapping
    public String salvar(Usuario usuario) {
        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));

        Papel papelAluno = pr.findByNome("ROLE_ALUNO");
        if (papelAluno != null) {
            List<Papel> papeis = new ArrayList<>();
            papeis.add(papelAluno);
            usuario.setPapeis(papeis);
        }

        ur.save(usuario);
        return "redirect:/login?cadastrado";
    }

    @GetMapping
    @PreAuthorize("hasRole('NUTRICIONISTA')")
    public ModelAndView listar() {
        ModelAndView mv = new ModelAndView("usuarios/lista");
        mv.addObject("usuarios", ur.findAll());
        return mv;
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('NUTRICIONISTA')")
    public ModelAndView selecionarUsuario(@PathVariable Long id) {
        Optional<Usuario> opt = ur.findById(id);
        if (opt.isEmpty()) {
            return new ModelAndView("redirect:/usuarios");
        }
        ModelAndView mv = new ModelAndView("usuarios/edit");
        mv.addObject("usuario", opt.get());
        mv.addObject("papeis", pr.findAll());
        return mv;
    }

    @PostMapping("/{id}")
    @PreAuthorize("hasRole('NUTRICIONISTA')")
    public String salvarPapeis(@PathVariable Long id, Usuario usuarioForm) {
        Optional<Usuario> opt = ur.findById(id);
        if (opt.isPresent()) {
            Usuario usuarioOriginal = opt.get();
            usuarioOriginal.setPapeis(usuarioForm.getPapeis());
            ur.save(usuarioOriginal);
        }
        return "redirect:/usuarios";
    }
}
