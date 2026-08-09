package com.wallet.service.impl;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.wallet.config.CustomUserDetails;
import com.wallet.dto.response.TransactionProfileResponse;
import com.wallet.repository.TransactionRepository;
import com.wallet.service.TransactionService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {

	private final CustomUserDetailsService customUserDetailsService;
	private final TransactionRepository transactionRepository;
	
	@Override
	public Page<TransactionProfileResponse> send(int pageNo, int pageSize, String sortBy, String sortDir,
			String search) {
		Sort sort = null;
		if (sortDir.equalsIgnoreCase("ASC")) {
			sort = Sort.by(sortBy).ascending();
		} else {
			sort = Sort.by(sortBy).descending();
		}
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
		
		Long senderId = customUserDetails.getUser().getId();
		
		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
		
		Page<TransactionProfileResponse> sendTransactionPage = transactionRepository.findSendTransactions(senderId , pageable);
		
		return sendTransactionPage;
	}
//
//	@Override
//	public List<TransactionProfileResponse> receive(int pageNo, int pageSize, String sortBy, String sortDir,
//			String search) {
//		Sort sort = null;
//		if (sortDir.equalsIgnoreCase("ASC")) {
//			sort = Sort.by(sortBy).ascending();
//		} else {
//			sort = Sort.by(sortBy).descending();
//		}
//		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
//
//		return null;
//	}
//
//	@Override
//	public List<TransactionProfileResponse> all(int pageNo, int pageSize, String sortBy, String sortDir,
//			String search) {
//		Sort sort = null;
//		if (sortDir.equalsIgnoreCase("ASC")) {
//			sort = Sort.by(sortBy).ascending();
//		} else {
//			sort = Sort.by(sortBy).descending();
//		}
//		Pageable pageable = PageRequest.of(pageNo, pageSize, sort);
//
//		return null;
//	}

}
