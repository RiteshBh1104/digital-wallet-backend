package com.wallet.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.wallet.dto.response.ApiResponse;
import com.wallet.dto.response.TransactionProfileResponse;
import com.wallet.service.TransactionService;

import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;


    @GetMapping("/send")
    public ResponseEntity<ApiResponse<List<TransactionProfileResponse>>> send(
            @RequestParam(required = false, defaultValue = "0") int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            @RequestParam(required = false, defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false, defaultValue = "DESC") String sortDir,
            @RequestParam(required = false) String search) {

        List<TransactionProfileResponse> response =
                transactionService.send(
                        pageNo,
                        pageSize,
                        sortBy,
                        sortDir,
                        search);

        return ResponseEntity.ok(
                ApiResponse.responseCreated(
                        "List of Send transactions",
                        response));
    }


    @GetMapping("/receive")
    public ResponseEntity<ApiResponse<List<TransactionProfileResponse>>> receive(
            @RequestParam(required = false, defaultValue = "0") int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            @RequestParam(required = false, defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false, defaultValue = "DESC") String sortDir,
            @RequestParam(required = false) String search) {

        List<TransactionProfileResponse> response =
                transactionService.receive(
                        pageNo,
                        pageSize,
                        sortBy,
                        sortDir,
                        search);

        return ResponseEntity.ok(
                ApiResponse.responseCreated(
                        "List of Receive transactions",
                        response));
    }


    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<TransactionProfileResponse>>> all(
            @RequestParam(required = false, defaultValue = "0") int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            @RequestParam(required = false, defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false, defaultValue = "DESC") String sortDir,
            @RequestParam(required = false) String search) {

        List<TransactionProfileResponse> response =
                transactionService.all(
                        pageNo,
                        pageSize,
                        sortBy,
                        sortDir,
                        search);

        return ResponseEntity.ok(
                ApiResponse.responseCreated(
                        "List of All transactions",
                        response));
    }


    @GetMapping("/between")
    public ResponseEntity<ApiResponse<List<TransactionProfileResponse>>> between(
            @RequestParam String identifier,
            @RequestParam(required = false, defaultValue = "0") int pageNo,
            @RequestParam(required = false, defaultValue = "5") int pageSize,
            @RequestParam(required = false, defaultValue = "createdAt") String sortBy,
            @RequestParam(required = false, defaultValue = "DESC") String sortDir) {

        List<TransactionProfileResponse> response =
                transactionService.between(
                        identifier,
                        pageNo,
                        pageSize,
                        sortBy,
                        sortDir);

        return ResponseEntity.ok(
                ApiResponse.responseCreated(
                        "Transactions between current user and requested user",
                        response));
    }
}