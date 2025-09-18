package com.fixit.townclap.helper;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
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
@MappedSuperclass
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class ImmutableDetail 
{

	@Id
	@Builder.Default
    @Column(unique = true, updatable = false, length = 10)
    private String id = UUID.randomUUID().toString();
	
	/**
	 * Creation date time of the entity
	 */
	@CreatedDate
	@Column(updatable = false, nullable = false)
    private LocalDateTime createdOn;
	
	/**
	 * AccessLogId
	 */
	@CreatedBy
	@Column(updatable = false, nullable = false, columnDefinition = "CHAR(10)")
	private String createdBy;
}
