package com.fixit.townclap.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fixit.townclap.dto.request.AccountRequest;
import com.fixit.townclap.dto.response.AccountResponse;
import com.fixit.townclap.entity.AccountDetail;
import com.fixit.townclap.mapper.AccountMapper;
import com.fixit.townclap.repository.AccountRepository;

@Service
public class AccountService 
{

	@Autowired
	private AccountRepository accountRepo;
	
	@Autowired
	private AccountMapper accountMapper;
	
	public AccountResponse save(AccountRequest accountRequest)
	{
		AccountDetail accountDetail = accountRepo.save(accountMapper.toEntity(accountRequest));
		return accountMapper.toResponse(accountDetail);
	}
	
}
