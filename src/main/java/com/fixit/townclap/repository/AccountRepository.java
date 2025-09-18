package com.fixit.townclap.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fixit.townclap.entity.AccountDetail;

public interface AccountRepository extends JpaRepository<AccountDetail, String>
{

}
