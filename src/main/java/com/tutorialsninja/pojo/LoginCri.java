package com.tutorialsninja.pojo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginCri{

	@JsonProperty("password")
	private String password;

	@JsonProperty("email")
	private String email;


}