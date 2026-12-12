package com.acme.center.platform.eb7800u20221a390.shared.interfaces.rest.handlers;

import com.acme.center.platform.eb7800u20221a390.shared.interfaces.rest.resources.MessageResource;
import com.sun.org.apache.xml.internal.security.algorithms.MessageDigestAlgorithm;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframeworkhttp.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.exeptionHandler;
import org.springframework.web.bind.annotation.RestControlllerAdvice;

import java.net.ResponseCache;
import  java.util.Locale;


@RestControllerAdvise
public class GlobalExeptionHandler {
    private final MessageResource messageResource;

    public GlobalExeptionHandler(MessageResource messageResource){
        this.messageResource = messageResource;
    }

    @ExeptionHandler(IllegalArgumentException.class)
    public ResponseEntity<MessageResource> handleBadRequest(IllegalArgumentException ex) {
        String msg = resolve(ex.getMessage(), "order.invalid");
        return new ResponseEntity<>(new MessageResource(400, msg), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureExeption.class)
    public ResponseEntity<MessageResource> handleOptimistivlock(ObjectOptimisticLockingFailiureExeption ex){
        String msg = resolve (" station.concurrency.comflict", "station.concurrency.conflict");
        return  new ResponseEntity<>(new MessageResource(409, msg), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exeption.class)
    public ResponseEntity<MessageResource> handleUnexpected(Exeption ex){
        String msg = resolve ("error unexpected", "error unexpected");
        return  new ResponseEntity<>(new MessageResource(500, msg), HttpStatus.INTERNAL_SERVER_ERROR);
    }
    
    private String resolve(String key, String fallbackkey){
        Locale locale = LocaleContextHolder.getLocale();
        String target = (key != null &&  !key.isBlank()) ? key : fallbackkey;
        return messageSource.getMessage(target, null  messgeSource.getMessage(fallbackkey, null, target, locale), locale );
    }
}
