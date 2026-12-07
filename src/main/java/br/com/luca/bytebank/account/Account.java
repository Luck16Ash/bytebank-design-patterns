package br.com.luca.bytebank.account;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity @Table(name = "accounts")
public class Account {
    @Id private UUID id;
    @Column(nullable=false, length=120) private String owner;
    @Column(nullable=false, precision=15, scale=2) private BigDecimal balance;
    protected Account() {}
    public Account(String owner, BigDecimal openingBalance) {
        if (owner == null || owner.isBlank()) throw new IllegalArgumentException("Titular obrigatorio");
        if (openingBalance == null || openingBalance.signum() < 0) throw new IllegalArgumentException("Saldo inicial invalido");
        this.id=UUID.randomUUID(); this.owner=owner; this.balance=openingBalance;
    }
    public void deposit(BigDecimal amount) { validate(amount); balance=balance.add(amount); }
    public void withdraw(BigDecimal amount) {
        validate(amount);
        if (balance.compareTo(amount)<0) throw new IllegalArgumentException("Saldo insuficiente");
        balance=balance.subtract(amount);
    }
    private void validate(BigDecimal amount) {
        if (amount==null || amount.signum()<=0) throw new IllegalArgumentException("Valor deve ser maior que zero");
    }
    public UUID getId(){return id;} public String getOwner(){return owner;} public BigDecimal getBalance(){return balance;}
}
