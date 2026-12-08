
package com.dhyey.ems.exception;

public class DuplicateEmployeeDataException
        extends IllegalArgumentException {

    public DuplicateEmployeeDataException(String message) {
        super(message);
    }
}
