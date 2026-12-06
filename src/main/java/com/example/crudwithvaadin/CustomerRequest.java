package com.example.crudwithvaadin;

/**
 * JSON body of POST and PUT requests. It has no id: the id comes from the
 * database (POST) or from the URL (PUT).
 */
public record CustomerRequest(String firstName, String lastName, String email) {
}
