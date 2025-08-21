package com.ivoligo.messagereceiver.controller;

import com.ivoligo.messagereceiver.model.MessageRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api")
public class MessageController {

    private static final String RESPONSE = "Сообщение получено";

    @PostMapping("/receive")
    public String receive(@RequestBody MessageRequest message) {

        log.info("Получено сообщение: {}", message.text());
        return RESPONSE;
    }
}
