package br.com.luca.bytebank.operation;
import br.com.luca.bytebank.account.Account;
import java.math.BigDecimal;
public interface AccountOperation {
    OperationType type();
    void execute(Account account, BigDecimal amount);
}
