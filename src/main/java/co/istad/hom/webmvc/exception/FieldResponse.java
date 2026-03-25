package co.istad.hom.webmvc.exception;

public record FieldResponse(
        String field,
        String message
) {
}