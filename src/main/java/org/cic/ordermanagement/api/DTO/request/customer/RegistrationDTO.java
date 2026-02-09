package org.cic.ordermanagement.api.DTO.request.customer;
import jakarta.validation.constraints.*;


public class RegistrationDTO {
    @NotBlank (message = "First Name is Required")
    @NotNull (message = "First Name is Required")
    @Pattern(
            regexp = "^\\p{L}+([\\p{L} \\-'.]*\\p{L}+)*$",
            message = "First Name should contain only letters"
    )
    private String firstName;

    @NotBlank (message = "Last Name is Required")
    @NotNull (message = "Last Name is Required")
    @Pattern(
            regexp = "^\\p{L}+([\\p{L} \\-'.]*\\p{L}+)*$",
            message = "Last Name should contain only letters"
    )
    private String lastName;

    @NotBlank (message = "Email is Required")
    @NotNull (message = "Email is Required")
    @Email (message = "Invalid Email Format")
    private String email;

    @NotBlank (message = "Password is Required")
    @NotNull (message = "Password is Required")
    //@Size(min = 8, message = "Password must be at least 8 characters")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).{8,}$",
            message = "Password must contain at least 1 Upper case character, 1 lower case character, 1 digit, 1 special character, and be at least 8 characters long"
    )
    private String password;


    @NotBlank(message = "Phone Number is Required")
    @NotNull(message = "Phone Number is Required")
    @Pattern(
            regexp = "^01[0-9]{9}$",
            message = "Invalid Egyptian phone number"
    )
    private String phone;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }
}
