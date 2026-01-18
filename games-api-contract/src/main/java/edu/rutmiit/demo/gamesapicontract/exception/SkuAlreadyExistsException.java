package edu.rutmiit.demo.gamesapicontract.exception;

public class SkuAlreadyExistsException extends RuntimeException {
    public SkuAlreadyExistsException(String sku) {
        super("Game with SKU=" + sku + " already exists");
    }
}
