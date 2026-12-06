package com.example.crudwithvaadin;

/**
 * JSON body of every error response, for example:
 * {"status":404,"error":"Not Found","message":"Customer with id 99 not found"}
 */
public record ErrorResponse(int status, String error, String message) {
}
