package com.projeto.Projeto_Usuario.business;

import com.projeto.Projeto_Usuario.infrastu.entitys.Usuario;
import com.projeto.Projeto_Usuario.infrastu.repository.UsuarioRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository repositorio;

    public UsuarioService(UsuarioRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void salvaUsuario(Usuario usuario) {
        repositorio.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {

        return repositorio.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Email não encontrado"));

    }

    public void deletaUsuarioPorEmail(String email) {
        repositorio.deleteByEmail(email);
    }

    public void atualizaUsuarioPorId(Integer id, Usuario usuario) {
        Usuario usuarioEntity = repositorio.findById(id).orElseThrow(() ->
               new RuntimeException("Usuario não encontrado") );

        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ? usuario.getNome() :
                        usuarioEntity.getNome())

                .nome(usuario.getNome() != null ? usuario.getNome() :
                        usuarioEntity.getNome())

                .id(usuarioEntity.getId())
                .build();

        repositorio.save(usuarioAtualizado);
    }

}
