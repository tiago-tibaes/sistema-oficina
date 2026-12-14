package br.com.fiap.techchallenge.sistema_oficina.estoque.domain.shared;

import br.com.fiap.techchallenge.sistema_oficina.shared.exception.DomainException;

public abstract class BusinessException extends DomainException {

    private final String errorCode;

    protected BusinessException(String message, String errorCode){
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode(){
        return errorCode;
    }
}
