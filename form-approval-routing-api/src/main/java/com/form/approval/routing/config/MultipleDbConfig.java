/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.form.approval.routing.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
public class MultipleDbConfig {

	@Primary
	@Bean(name = "dev-approval-routing-ds")
	@ConfigurationProperties(prefix = "spring.datasource")
	public HikariDataSource devApprovalRoutingDataSource() {
		return new HikariDataSource();
	}

	@Primary
	@Bean(name = "dev-approval-routing-named-param-jdbc-template")
	public NamedParameterJdbcTemplate devApprovalRoutingNamedParameterJdbcTemplate(
			@Qualifier("dev-approval-routing-ds") HikariDataSource dsDevApprovalRouting) {
		return new NamedParameterJdbcTemplate(dsDevApprovalRouting);
	}

	// Secondary datasource (DEV_jcboeactionform)
	@Bean(name = "dev-jcboeactionform-ds")
	@ConfigurationProperties(prefix = "spring.datasource.dev-jcboeactionform")
	public HikariDataSource devJcboeActionFormDataSource() {
		return new HikariDataSource();
	}

	@Bean(name = "dev-jcboeactionform-named-param-jdbc-template")
	public NamedParameterJdbcTemplate devJcboeActionFormNamedParameterJdbcTemplate(
			@Qualifier("dev-jcboeactionform-ds") HikariDataSource dsDevJcboeActionForm) {
		return new NamedParameterJdbcTemplate(dsDevJcboeActionForm);
	}

	// Secondary datasource (DEV_jcboe_budget_transfer)
	@Bean(name = "dev-jcboe-budget-transfer-ds")
	@ConfigurationProperties(prefix = "spring.datasource.dev-jcboebudgettransfer")
	public HikariDataSource devJcboeBudgetTransferDataSource() {
		return new HikariDataSource();
	}

	@Bean(name = "dev-jcboebudgettransfer-named-param-jdbc-template")
	public NamedParameterJdbcTemplate devJcboeBudgetTransferNamedParameterJdbcTemplate(
			@Qualifier("dev-jcboe-budget-transfer-ds") HikariDataSource dsDevJcboeBudgetTransfer) {
		return new NamedParameterJdbcTemplate(dsDevJcboeBudgetTransfer);
	}

	// Secondary datasource (DEV_jcboe_transport_request)
	@Bean(name = "dev-jcboe-transport-request-ds")
	@ConfigurationProperties(prefix = "spring.datasource.dev-jcboetransportrequest")
	public HikariDataSource devJcboeTransportRequestDataSource() {
		return new HikariDataSource();
	}

	@Bean(name = "dev-jcboetransportrequest-named-param-jdbc-template")
	public NamedParameterJdbcTemplate devJcboeTransportRequestNamedParameterJdbcTemplate(
			@Qualifier("dev-jcboe-transport-request-ds") HikariDataSource dsDevJcboeTransportRequest) {
		return new NamedParameterJdbcTemplate(dsDevJcboeTransportRequest);
	}
	
	// Secondary datasource (DEV_jcboe_connectivity_form)
	@Bean(name = "dev-jcboe-jcboeconnectivityform-ds")
	@ConfigurationProperties(prefix = "spring.datasource.dev-jcboeconnectivityform")
	public HikariDataSource devJcboeJcboeConnectivityformSource() {
		return new HikariDataSource();
	}
	
	@Bean(name = "dev-jcboeconnectivityform-named-param-jdbc-template")
	public NamedParameterJdbcTemplate devjcboeconnectivityformNamedParameterJdbcTemplate(
			@Qualifier("dev-jcboe-jcboeconnectivityform-ds") HikariDataSource dsDevJcboeConnectivityform) {
		return new NamedParameterJdbcTemplate(dsDevJcboeConnectivityform);
	}
}
