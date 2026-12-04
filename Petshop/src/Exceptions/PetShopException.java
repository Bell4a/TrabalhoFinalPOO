package Exceptions;

// No mínimo 1 classe de exceção(que extends RuntimeException) e que seja utilizada em alguma exceção/exception

public class PetShopException extends RuntimeException {
    public PetShopException(String mensagem) {
        super(mensagem);
    }
}
