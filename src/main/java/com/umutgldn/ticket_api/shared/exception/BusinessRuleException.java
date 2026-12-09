package com.umutgldn.ticket_api.shared.exception;

public abstract class BusinessRuleException extends BusinessException {

    protected BusinessRuleException(String code, String message) {
        super(code, message);
    }
}
