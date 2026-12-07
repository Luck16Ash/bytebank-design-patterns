package br.com.luca.bytebank.operation;
import org.springframework.stereotype.Component;
import java.util.*;
@Component
public class OperationFactory {
    private final Map<OperationType, AccountOperation> strategies = new EnumMap<>(OperationType.class);
    public OperationFactory(List<AccountOperation> operations) {
        operations.forEach(operation -> strategies.put(operation.type(), operation));
    }
    public AccountOperation get(OperationType type) {
        AccountOperation operation=strategies.get(type);
        if(operation==null) throw new IllegalArgumentException("Operacao invalida");
        return operation;
    }
}
