package exceptions;

import java.io.IOException;

public class FileException extends Exception {
    public FileException(String message) {
        super(message);
    }
    
    public FileException(String message, IOException e) {
        super(message, e);
    }
}