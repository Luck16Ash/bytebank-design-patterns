package br.com.luca.bytebank.account;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;
class AccountTest {
    @Test void depositsIncreaseBalance(){
        Account a=new Account("Luca",new BigDecimal("100.00")); a.deposit(new BigDecimal("50.00"));
        assertEquals(new BigDecimal("150.00"),a.getBalance());
    }
    @Test void withdrawalCannotOverdraw(){
        Account a=new Account("Luca",new BigDecimal("20.00"));
        assertThrows(IllegalArgumentException.class,()->a.withdraw(new BigDecimal("30.00")));
        assertEquals(new BigDecimal("20.00"),a.getBalance());
    }
}
