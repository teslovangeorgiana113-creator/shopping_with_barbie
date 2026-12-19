package exceptions;

public class GameNotFinishedException extends RuntimeException{
    public GameNotFinishedException(String message){
        super(message);
    }
}
