package Teste.Final.demo.CooperativeMagmentSystem.Exception;

public class DuplicateResourceException extends RuntimeException{
    public DuplicateResourceException(String message){
        super("There is already a resource with the same name");
    }
}
