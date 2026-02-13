package com.rh.edoctorat_backend.exceptions;

public class exceptionEmail {

  public static class EmailAlreadyExistsException extends RuntimeException {
        public EmailAlreadyExistsException() {
            super("Email already exists");
        }
    }

    public static class InvalidTokenException extends RuntimeException {
        public InvalidTokenException() {
            super("Invalid token");
        }
    }
    public static class ExpiredTokenException extends RuntimeException {
        public ExpiredTokenException() {
            super("Token has expired");
        }
    }
    public static class TokenExpiredException extends RuntimeException {
        public TokenExpiredException() {
            super("Token has expired");
        }
    }
}
