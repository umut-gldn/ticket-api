package com.umutgldn.ticket_api.shared.exception;

public abstract class ConflictException extends BusinessException {

    protected ConflictException(String code, String message) {
        super(code, message);
    }
}
