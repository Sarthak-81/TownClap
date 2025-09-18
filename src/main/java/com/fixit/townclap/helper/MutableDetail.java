package com.fixit.townclap.helper;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public class MutableDetail 
{

	@Id
	@Builder.Default
    @Column(unique = true, updatable = false, length = 36)
    private String id = UUID.randomUUID().toString();
	
	@CreatedDate
	@Builder.Default
	@Column(updatable = false, nullable = false)
    private LocalDateTime createdOn = LocalDateTime.now();
	
	@CreatedBy
	@Builder.Default
	@Column(updatable = false, nullable = false, columnDefinition = "CHAR(36)")
	private String createdBy = "ADMIN";
	
	@LastModifiedDate
	@Builder.Default
	@Column(nullable = false)
    private LocalDateTime updatedOn = LocalDateTime.now();
    
	@LastModifiedBy
	@Builder.Default
	@Column(nullable = false, columnDefinition = "CHAR(36)")
	private String updatedBy = "ADMIN";
}
