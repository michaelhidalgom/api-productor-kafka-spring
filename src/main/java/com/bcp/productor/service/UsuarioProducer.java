package com.bcp.productor.service;

import com.bcp.productor.model.UsuarioRegistrado; // Clase generada automáticamente
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UsuarioProducer {

    // Usamos el KafkaTemplate que provee la dependencia spring-kafka
    private final KafkaTemplate<String, UsuarioRegistrado> kafkaTemplate;

    // Nombre del tópico donde enviaremos los datos
    private final String TOPIC = "usuarios-topic";

    public UsuarioProducer(KafkaTemplate<String, UsuarioRegistrado> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviarUsuario(UsuarioRegistrado usuario) {
        log.info("Enviando usuario a Kafka: {}", usuario);
        // Enviamos el mensaje al broker que corre en el puerto 9092
        this.kafkaTemplate.send(TOPIC, String.valueOf(usuario.getId()), usuario);
    }
}