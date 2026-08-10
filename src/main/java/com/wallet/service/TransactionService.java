package com.wallet.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.wallet.dto.response.TransactionProfileResponse;

public interface TransactionService {

	List<TransactionProfileResponse> send(int pageNo, int pageSize, String sortBy, String sortDir, String search);

	List<TransactionProfileResponse> receive(int pageNo, int pageSize, String sortBy, String sortDir, String search);

	List<TransactionProfileResponse> all(int pageNo, int pageSize, String sortBy, String sortDir, String search);

	List<TransactionProfileResponse> between(String identifier, int pageNo, int pageSize, String sortBy,
			String sortDir);
}