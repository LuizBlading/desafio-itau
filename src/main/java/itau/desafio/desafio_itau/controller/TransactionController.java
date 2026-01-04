package itau.desafio.desafio_itau.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import itau.desafio.desafio_itau.dto.TransactionDTO;
import lombok.extern.slf4j.Slf4j;


@RestController
// @RequestMapping(value = "/transacao", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
@RequestMapping("/transacao")
@Slf4j
public class TransactionController {

    @PostMapping
    public ResponseEntity sendTransaction(@RequestBody TransactionDTO transactionDTO) {
        return new ResponseEntity<>(HttpStatus.CREATED);
    }
}
