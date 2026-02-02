package com.projeto.Projeto_Usuario.controller;


import com.projeto.Projeto_Usuario.business.UsuarioService;
import com.projeto.Projeto_Usuario.infrastu.entitys.Usuario;
import com.projeto.Projeto_Usuario.infrastu.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor

public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<Void>  salvarUsuario(@RequestBody Usuario usuario){


        usuarioService.salvaUsuario(usuario);
        return  ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));

    }

    @DeleteMapping
    public ResponseEntity<Void> deletarUsuarioPorEmail(@RequestParam String email){

        usuarioService.deletaUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }
    @PutMapping
    public ResponseEntity<Void> atualizarUsuarioPorEmail(@RequestParam Integer id, @RequestBody Usuario usuario){

        usuarioService.atualizaUsuarioPorId(id, usuario);
        return ResponseEntity.ok().build();
    }
}
