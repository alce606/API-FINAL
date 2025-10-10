package br.itb.projeto.app.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import br.itb.projeto.app.model.entity.Usuario;
import br.itb.projeto.app.rest.response.MessageResponse;
import br.itb.projeto.app.service.UsuarioService;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/findById/{id}")
    public ResponseEntity<Usuario> findById(@PathVariable long id) {
        Usuario usuario = usuarioService.findById(id);
        if (usuario == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(usuario);
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Usuario>> findAll() {
        List<Usuario> usuarios = usuarioService.findAll();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/findAllAtivos")
    public ResponseEntity<List<Usuario>> findAllAtivos() {
        List<Usuario> usuarios = usuarioService.findAllByStatus("ATIVO");
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping("/save")
    public ResponseEntity<MessageResponse> save(@RequestBody Usuario usuario) {
        Usuario _usuario = usuarioService.save(usuario);
        if (_usuario != null) {
            return ResponseEntity.ok(new MessageResponse("Conta de Usuário criada com sucesso!"));
        }
        return ResponseEntity.badRequest().body(new MessageResponse("Erro ao criar conta."));
    }

    @PostMapping("/create")
    public ResponseEntity<MessageResponse> create(@RequestBody Usuario usuario) {
        Usuario _usuario = usuarioService.create(usuario);
        if (_usuario != null) {
            return ResponseEntity.ok(new MessageResponse("Conta de Usuário criada com sucesso!"));
        }
        return ResponseEntity.badRequest().body(new MessageResponse("Erro ao criar conta. E-mail já existente."));
    }

    @PutMapping("/editar/{id}")
    public ResponseEntity<MessageResponse> editar(@PathVariable long id,
            @RequestParam(required = false) MultipartFile file,
            @ModelAttribute Usuario usuario) {

        Usuario _usuario = usuarioService.editar(file, id, usuario);

        if (_usuario != null) {
            return ResponseEntity.ok(new MessageResponse("Usuário alterado com sucesso!"));
        }
        return ResponseEntity.badRequest().body(new MessageResponse("Usuário não encontrado ou erro na alteração!"));
    }

    @PutMapping("/alterarSenha/{email}")
    public ResponseEntity<MessageResponse> alterarSenha(@PathVariable String email, @RequestBody Usuario usuario) {
        Usuario _usuario = usuarioService.alterarSenha(email, usuario.getSenha());
        if (_usuario != null) {
            return ResponseEntity.ok(new MessageResponse("Senha alterada com sucesso!"));
        }
        return ResponseEntity.badRequest().body(new MessageResponse("Erro ao alterar senha!"));
    }

    @PutMapping("/inativar/{id}")
    public ResponseEntity<MessageResponse> inativar(@PathVariable long id) {
        Usuario _usuario = usuarioService.inativar(id);
        if (_usuario != null) {
            return ResponseEntity.ok(new MessageResponse("Conta de Usuário inativada com sucesso!"));
        }
        return ResponseEntity.badRequest().body(new MessageResponse("Erro ao inativar usuário!"));
    }

    @PutMapping("/reativar/{id}")
    public ResponseEntity<MessageResponse> reativar(@PathVariable long id) {
        Usuario _usuario = usuarioService.reativar(id);
        if (_usuario != null) {
            return ResponseEntity.ok(new MessageResponse("Conta de Usuário reativada com sucesso!"));
        }
        return ResponseEntity.badRequest().body(new MessageResponse("Erro ao reativar usuário!"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario usuario) {
        Usuario _usuario = usuarioService.login(usuario.getEmail(), usuario.getSenha());
       
        if (_usuario != null) {
            return ResponseEntity.ok(_usuario);
        }

        return ResponseEntity.badRequest().body(new MessageResponse("Dados Incorretos!"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<MessageResponse> delete(@PathVariable Long id) {
        boolean isDeleted = usuarioService.deleteById(id);

        if (isDeleted) {
            return ResponseEntity.ok(new MessageResponse("Usuário deletado com sucesso!"));
        }

        return ResponseEntity.badRequest().body(new MessageResponse("Usuário não encontrado!"));
    }

    @PutMapping("/alterar/{id}")
    public ResponseEntity<MessageResponse> alterarUsuario(
            @PathVariable long id,
            @RequestParam(required = false) MultipartFile foto,
            @ModelAttribute Usuario usuario) {

        Usuario _usuario = usuarioService.alterarUsuario(id, usuario, foto);

        if (_usuario != null) {
            return ResponseEntity.ok(new MessageResponse("Usuário alterado com sucesso!"));
        } else {
            return ResponseEntity.badRequest().body(new MessageResponse("Usuário não encontrado ou erro na alteração!"));
        }
    }
}
