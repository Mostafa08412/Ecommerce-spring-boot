package com.fawrynsquare.ecommerce.Product;

public class ProductException {

    public static class NotFound extends RuntimeException {
        public NotFound(String message) {
            super(message);
        }
    }

    public static class Exists extends RuntimeException {
        public Exists(String message) {
            super(message);
        }
    }

    public static class InsufficientStock extends RuntimeException {
        public InsufficientStock(String message) {
            super(message);
        }
    }

    public static class InvalidPrice extends RuntimeException {
        public InvalidPrice(String message) {
            super(message);
        }
    }
}