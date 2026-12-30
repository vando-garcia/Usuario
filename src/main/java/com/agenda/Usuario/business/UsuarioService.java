package com.agenda.Usuario.business;

import com.agenda.Usuario.business.converter.UsuarioConverter;
import com.agenda.Usuario.business.dto.UsuarioDTO;
import com.agenda.Usuario.infrastructure.entity.Usuario;
import com.agenda.Usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;

    public UsuarioDTO salvaUsuario(UsuarioDTO usuarioDTO){
        Usuario usuario = usuarioConverter.paraUsuario(usuarioDTO);
         usuario = usuarioRepository.save(usuario);
         return usuarioConverter.paraUsuarioDTO(usuario);
    }
}
