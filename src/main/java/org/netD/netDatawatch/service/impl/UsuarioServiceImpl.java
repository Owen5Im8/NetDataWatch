package org.netD.netDatawatch.service.impl;

import lombok.RequiredArgsConstructor;
import org.netD.netDatawatch.dto.Login;
import org.netD.netDatawatch.model.Servicio;
import org.netD.netDatawatch.model.Usuario;
import org.netD.netDatawatch.repository.ServicioRepository;
import org.netD.netDatawatch.repository.UsuarioRepository;
import org.netD.netDatawatch.service.ServicioService;
import org.netD.netDatawatch.service.UsuarioService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService
{
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Usuario> findAll()
    {
        return usuarioRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Usuario> findById(Long id)
    {
        return usuarioRepository.findById(id);
    }

    @Override
    @Transactional
    public Usuario save(Usuario usuario)
    {
        return usuarioRepository.save(usuario);
    }

    @Override
    @Transactional
    public void deleteById(Long id)
    {
        usuarioRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(Long id)
    {
        return usuarioRepository.existsById(id);
    }

    @Override
    public Usuario findByLogin(Login login) {
        return usuarioRepository.findByLo;
    }
}
