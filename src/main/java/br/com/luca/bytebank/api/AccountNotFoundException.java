package br.com.luca.bytebank.api;
import java.util.UUID;
public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(UUID id){super("Conta nao encontrada: "+id);}
}
