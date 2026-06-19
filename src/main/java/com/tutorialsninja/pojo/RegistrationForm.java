package com.tutorialsninja.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class RegistrationForm {

    @JsonProperty("FirstName")
    public String firstName;

    @JsonProperty("LastName")
    public String lastName;

    @JsonProperty("Email")
    public String email;

    @JsonProperty("Telephone")
    public String telephone;

    @JsonProperty("Password")
    public String password;

    public String[] toArray() {
        return new String[]{firstName, lastName, email, telephone, password};
    }
}
