package br.com.luca.bytebank.operation;
import br.com.luca.bytebank.account.Account;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
@Component
public class WithdrawOperation implements AccountOperation {
    public OperationType type(){return OperationType.WITHDRAW;}
    public void execute(Account account, BigDecimal amount){account.withdraw(amount);}
}
