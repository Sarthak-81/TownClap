package com.fixit.townclap.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

import com.fixit.townclap.dto.request.AccountRequest;
import com.fixit.townclap.dto.response.AccountResponse;
import com.fixit.townclap.entity.AccountDetail;
import com.fixit.townclap.enums.RoleType;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountMapper 
{

	AccountDetail toEntity(AccountRequest request);

    AccountResponse toResponse(AccountDetail detail);

    List<AccountResponse> toResponseList(List<AccountDetail> details);
	
    default RoleType map(String role) {
        return RoleType.valueOf(role.toUpperCase()); // defensive against case issues
    }

    default String map(RoleType role) {
        return role.name();
    }
    
}
