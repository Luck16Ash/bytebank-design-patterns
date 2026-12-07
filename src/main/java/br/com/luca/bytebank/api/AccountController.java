package br.com.luca.bytebank.api;
import br.com.luca.bytebank.account.*;
import br.com.luca.bytebank.operation.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.UUID;

@RestController @RequestMapping("/api/accounts")
public class AccountController {
    private final AccountRepository repository;
    private final OperationFactory factory;
    public AccountController(AccountRepository repository, OperationFactory factory){this.repository=repository;this.factory=factory;}

    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse create(@Valid @RequestBody CreateAccountRequest request) {
        return AccountResponse.from(repository.save(new Account(request.owner(),request.openingBalance())));
    }
    @GetMapping("/{id}")
    public AccountResponse find(@PathVariable UUID id){return AccountResponse.from(findAccount(id));}
    @PostMapping("/{id}/operations")
    public AccountResponse operate(@PathVariable UUID id,@Valid @RequestBody OperationRequest request) {
        Account account=findAccount(id);
        factory.get(request.type()).execute(account,request.amount());
        return AccountResponse.from(repository.save(account));
    }
    private Account findAccount(UUID id){return repository.findById(id).orElseThrow(()->new AccountNotFoundException(id));}

    public record CreateAccountRequest(@NotBlank String owner,@NotNull @DecimalMin("0.00") BigDecimal openingBalance){}
    public record OperationRequest(@NotNull OperationType type,@NotNull @DecimalMin("0.01") BigDecimal amount){}
    public record AccountResponse(UUID id,String owner,BigDecimal balance){
        static AccountResponse from(Account a){return new AccountResponse(a.getId(),a.getOwner(),a.getBalance());}
    }
}
