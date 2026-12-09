package com.umutgldn.ticket_api.shared.exception;

public class NotFoundException extends BusinessException{

    protected NotFoundException(String code, String message) {
        super(code, message);
    }
}
