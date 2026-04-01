package vujovic.net.Proba1.exception;

import java.io.Serial;

public class UserException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 4219570618175130763L;
    private String resurceName;
    private String fieldName;
    private Object fieldValue;

    public UserException(String resurceName,
                         String fieldName,
                         Object fieldValue) {
        super(String.format("%s not found with %s: %s!",resurceName,fieldName,fieldValue));
        this.resurceName = resurceName;
        this.fieldName = fieldName;
        this.fieldValue = fieldValue;
    }

    public String getResurceName() {
        return resurceName;
    }

    public String getFieldName() {
        return fieldName;
    }

    public Object getFieldValue() {
        return fieldValue;
    }
}
