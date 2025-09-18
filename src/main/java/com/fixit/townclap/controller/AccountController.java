package com.fixit.townclap.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fixit.townclap.dto.request.AccountRequest;
import com.fixit.townclap.dto.response.AccountResponse;
import com.fixit.townclap.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController 
{

	@Autowired
	private AccountService accountService;
	
	@PostMapping
	public ResponseEntity<AccountResponse> createAccount(@RequestBody AccountRequest accountRequest)
	{
		AccountResponse savedAccount = accountService.save(accountRequest);
		return new ResponseEntity<AccountResponse>(savedAccount, HttpStatus.CREATED);
	}
	
}
