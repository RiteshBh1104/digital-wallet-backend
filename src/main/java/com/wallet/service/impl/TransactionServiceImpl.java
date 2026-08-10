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


    private Long getCurrentWalletId() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        CustomUserDetails customUserDetails =
                (CustomUserDetails) authentication.getPrincipal();

        return customUserDetails.getUser().getWallet().getId();
    }


    private Pageable getPageable(
            int pageNo,
            int pageSize,
            String sortBy,
            String sortDir) {

        Sort sort;

        if (sortDir.equalsIgnoreCase("ASC")) {
            sort = Sort.by(sortBy).ascending();
        } else {
            sort = Sort.by(sortBy).descending();
        }

        return PageRequest.of(pageNo, pageSize, sort);
    }


    @Override
    public List<TransactionProfileResponse> send(
            int pageNo,
            int pageSize,
            String sortBy,
            String sortDir,
            String search) {

        Long walletId = getCurrentWalletId();

        Pageable pageable =
                getPageable(pageNo, pageSize, sortBy, sortDir);

        return transactionRepository
                .findSendTransactions(walletId, pageable)
                .getContent();
    }


    @Override
    public List<TransactionProfileResponse> receive(
            int pageNo,
            int pageSize,
            String sortBy,
            String sortDir,
            String search) {

        Long walletId = getCurrentWalletId();

        Pageable pageable =
                getPageable(pageNo, pageSize, sortBy, sortDir);

        return transactionRepository
                .findReceivedTransactions(walletId, pageable)
                .getContent();
    }


    @Override
    public List<TransactionProfileResponse> all(
            int pageNo,
            int pageSize,
            String sortBy,
            String sortDir,
            String search) {

        Long walletId = getCurrentWalletId();

        Pageable pageable =
                getPageable(pageNo, pageSize, sortBy, sortDir);

        return transactionRepository
                .findAllTransactions(walletId, pageable)
                .getContent();
    }


    @Override
    public List<TransactionProfileResponse> between(
            String identifier,
            int pageNo,
            int pageSize,
            String sortBy,
            String sortDir) {

        Long walletId = getCurrentWalletId();

        Pageable pageable =
                getPageable(pageNo, pageSize, sortBy, sortDir);

        return transactionRepository
                .findTransactionsWithUser(
                        walletId,
                        identifier,
                        pageable)
                .getContent();
    }
}