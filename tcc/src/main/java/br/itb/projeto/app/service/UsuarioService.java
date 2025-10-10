package br.itb.projeto.app.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import br.itb.projeto.app.model.entity.Usuario;
import br.itb.projeto.app.model.repository.UsuarioRepository;
import jakarta.transaction.Transactional;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario findById(long id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        return usuario.orElse(null);
    }

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public List<Usuario> findAllByStatus(String status) {
        return usuarioRepository.findByStatusUsuario(status);
    }

    @Transactional
    public Usuario login(String email, String senha) {
        Usuario usuario = usuarioRepository.findByEmail(email);

        if (usuario != null && !usuario.getStatusUsuario().equals("INATIVO")) {
            byte[] decodedPass = Base64.getDecoder().decode(usuario.getSenha());

            if (new String(decodedPass).equals(senha)) {
                return usuario;
            }
        }
        return null;
    }

    public Usuario findByEmail(String email) {
        return usuarioRepository.findByEmail(email);
    }

    @Transactional
    public Usuario create(Usuario usuario) {
        Usuario _usuario = usuarioRepository.findByEmail(usuario.getEmail());
        if (_usuario == null) {
            if (usuario.getSenha() == null || usuario.getSenha().isEmpty()) {
                throw new IllegalArgumentException("Senha não pode ser vazia");
            }
            String senha = Base64.getEncoder().encodeToString(usuario.getSenha().getBytes());
            usuario.setSenha(senha);
            usuario.setDataCadastro(LocalDateTime.now());
            usuario.setStatusUsuario("ATIVO");

            return usuarioRepository.save(usuario);
        }
        return null;
    }

    @Transactional
    public Usuario save(Usuario usuario) {
        Usuario _usuario = usuarioRepository.findByEmail(usuario.getEmail());
        if (_usuario == null) {
            String senha = Base64.getEncoder().encodeToString(usuario.getSenha().getBytes());
            usuario.setSenha(senha);
            usuario.setDataCadastro(LocalDateTime.now());
            usuario.setStatusUsuario("ATIVO");

            return usuarioRepository.save(usuario);
        }
        return null;
    }

    @Transactional
    public Usuario alterarSenha(String email, String novaSenha) {
        Usuario _usuario = usuarioRepository.findByEmail(email);

        if (_usuario != null) {
            Usuario usuarioAtualizado = _usuario;
            String senha = Base64.getEncoder().encodeToString(novaSenha.getBytes());
            usuarioAtualizado.setSenha(senha);
            usuarioAtualizado.setStatusUsuario("ATIVO");
            usuarioAtualizado.setDataCadastro(LocalDateTime.now());
            return usuarioRepository.save(usuarioAtualizado);
        }
        return null;
    }

    @Transactional
    public Usuario editar(MultipartFile file, long id, Usuario usuario) {
        Optional<Usuario> _usuario = usuarioRepository.findById(id);
        
        if (_usuario.isPresent()) {
            Usuario usuarioAtualizado = _usuario.get();
            usuarioAtualizado.setNome(usuario.getNome());

            if (file != null && file.getSize() > 0) {
                try {
                    usuarioAtualizado.setFoto(file.getBytes());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            return usuarioRepository.save(usuarioAtualizado);
        }
        return null;
    }

    // Adicionando o método alterarUsuario
    @Transactional
    public Usuario alterarUsuario(long id, Usuario usuario, MultipartFile file) {
        Optional<Usuario> _usuario = usuarioRepository.findById(id);

        if (_usuario.isPresent()) {
            Usuario usuarioAtualizado = _usuario.get();

            if (usuario.getNome() != null && !usuario.getNome().isEmpty()) {
                usuarioAtualizado.setNome(usuario.getNome());
            }

            if (usuario.getEmail() != null && !usuario.getEmail().isEmpty()) {
                usuarioAtualizado.setEmail(usuario.getEmail());
            }

            if (usuario.getSenha() != null && !usuario.getSenha().isEmpty()) {
                String senhaCodificada = Base64.getEncoder().encodeToString(usuario.getSenha().getBytes());
                usuarioAtualizado.setSenha(senhaCodificada);
            }

            if (usuario.getNivelAcesso() != null) {
                usuarioAtualizado.setNivelAcesso(usuario.getNivelAcesso());
            }

            if (usuario.getStatusUsuario() != null && !usuario.getStatusUsuario().isEmpty()) {
                usuarioAtualizado.setStatusUsuario(usuario.getStatusUsuario());
            }

            if (file != null && file.getSize() > 0) {
                try {
                    usuarioAtualizado.setFoto(file.getBytes());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            usuarioAtualizado.setDataCadastro(LocalDateTime.now());
            return usuarioRepository.save(usuarioAtualizado);
        }
        return null;
    }

    @Transactional
    public Usuario inativar(long id) {
        Optional<Usuario> _usuario = usuarioRepository.findById(id);

        if (_usuario.isPresent()) {
            Usuario usuarioAtualizado = _usuario.get();
            usuarioAtualizado.setStatusUsuario("INATIVO");
            usuarioAtualizado.setDataCadastro(LocalDateTime.now());
            return usuarioRepository.save(usuarioAtualizado);
        }
        return null;
    }

    @Transactional
    public Usuario reativar(long id) {
        Optional<Usuario> _usuario = usuarioRepository.findById(id);

        if (_usuario.isPresent()) {
            Usuario usuarioAtualizado = _usuario.get();
            usuarioAtualizado.setStatusUsuario("ATIVO");
            usuarioAtualizado.setDataCadastro(LocalDateTime.now());
            return usuarioRepository.save(usuarioAtualizado);
        }
        return null;
    }

    @Transactional
    public boolean deleteById(long id) {
        Optional<Usuario> _usuario = usuarioRepository.findById(id);

        if (_usuario.isPresent()) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Transactional
    public Usuario alterarNome(long id, String novoNome) {
        Optional<Usuario> _usuario = usuarioRepository.findById(id);

        if (_usuario.isPresent()) {
            Usuario usuarioAtualizado = _usuario.get();
            usuarioAtualizado.setNome(novoNome);
            usuarioAtualizado.setDataCadastro(LocalDateTime.now());
            return usuarioRepository.save(usuarioAtualizado);
        }
        return null;
    }

    @Transactional
    public Usuario alterarNomeEmail(long id, String nome, String email) {
        Optional<Usuario> _usuario = usuarioRepository.findById(id);

        if (_usuario.isPresent()) {
            Usuario usuarioAtualizado = _usuario.get();

            if (nome != null && !nome.isEmpty()) {
                usuarioAtualizado.setNome(nome);
            }

            if (email != null && !email.isEmpty()) {
                usuarioAtualizado.setEmail(email);
            }

            usuarioAtualizado.setDataCadastro(LocalDateTime.now());
            return usuarioRepository.save(usuarioAtualizado);
        }
        return null;
    }
}
