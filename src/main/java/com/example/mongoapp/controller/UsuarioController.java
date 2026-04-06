package com.example.mongoapp.controller;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mongoapp.dto.UsuarioResponseDTO;
import com.example.mongoapp.dto.UsuarioResquestDTO;

import com.example.mongoapp.service.UsuarioService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

   /*  @GetMapping("/listar")
    public List<Usuario> listarTodos(){
        return usuarioService.listarTodos();
    }

    @PostMapping("/salvar")
    public Usuario salvarUsuario(@RequestBody Usuario usuario){
        return usuarioService.salvar(usuario);
    }
    
    @DeleteMapping("/excluir")
    public void excluirUsuario(@PathVariable String id){
        usuarioService.deletar(id);
    }
*/

@PostMapping
public UsuarioResponseDTO salvar(@RequestBody @Valid UsuarioResquestDTO dto){
    return usuarioService.salvar(dto);
}

}
