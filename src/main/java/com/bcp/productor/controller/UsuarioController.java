package com.bcp.productor.controller;

import com.bcp.productor.dto.UsuarioRequest;
import com.bcp.productor.model.UsuarioRegistrado;
import com.bcp.productor.service.UsuarioProducer;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioProducer usuarioProducer;

    // Inyectamos nuestro productor que ya no tiene errores rojos 🚀
    public UsuarioController(UsuarioProducer usuarioProducer) {
        this.usuarioProducer = usuarioProducer;
    }

    @PostMapping
    public String registrarUsuario(@RequestBody UsuarioRequest request) {
        // Mapeamos los datos de la petición al objeto Avro generado
        UsuarioRegistrado usuario = UsuarioRegistrado.newBuilder()
                .setId(request.getId())
                .setNombre(request.getNombre())
                .setEmail(request.getEmail())
                .build();

        usuarioProducer.enviarUsuario(usuario);
        return "Usuario enviado a Kafka exitosamente! ✅";
    }
}