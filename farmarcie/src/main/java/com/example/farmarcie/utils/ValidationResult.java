/** Clasa pentru validarea input-urilor
 * @author Popa MIhai
 * @version 30 decembrie 2024
 */

package com.example.farmarcie.utils;

public class ValidationResult {
    private boolean valid;
    private String errorMessage;

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
