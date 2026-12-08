
package com.dhyey.ems.exception;

public class BusinessRuleViolationException
        extends IllegalArgumentException {

    public BusinessRuleViolationException(String message) {
        super(message);
    }
}
