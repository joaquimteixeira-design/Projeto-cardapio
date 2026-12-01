package ProjetoCardapio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ProjetoCardapio.model.Usuario;
import ProjetoCardapio.repository.UsuarioRepository;

@Service
public class UsuarioDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioRepository ur;

    @Override
    public UserDetails loadUserByUsername(String matricula) throws UsernameNotFoundException {
        Usuario usuario = ur.findByMatricula(matricula);
        if (usuario == null) {
            throw new UsernameNotFoundException("Matrícula não encontrada: " + matricula);
        }
        return usuario;
    }
}
