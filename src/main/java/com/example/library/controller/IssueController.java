package com.example.library.controller;

import com.example.library.dto.IssueRequest;
import com.example.library.dto.IssueResponse;
import com.example.library.model.Issue;
import com.example.library.repository.BookRepository;
import com.example.library.repository.IssueRepository;
import com.example.library.repository.MemberRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/issues")
@RequiredArgsConstructor
public class IssueController {

    private final IssueRepository issueRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;

    @GetMapping
    public List<IssueResponse> getAllIssues() {
        return issueRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<IssueResponse> getIssueById(@PathVariable String id) {
        return issueRepository.findById(id)
                .map(this::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public IssueResponse createIssue(@Valid @RequestBody IssueRequest request) {
        // Verify book exists
        if (!bookRepository.existsById(request.getBookId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found");
        }
        // Verify member exists
        if (!memberRepository.existsById(request.getMemberId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Member not found");
        }

        Issue issue = new Issue();
        issue.setBookId(request.getBookId());
        issue.setMemberId(request.getMemberId());
        issue.setIssueDate(request.getIssueDate());
        issue.setDueDate(request.getDueDate());
        issue.setStatus(request.getStatus() != null ? request.getStatus() : "issued");
        
        Issue saved = issueRepository.save(issue);
        return toResponse(saved);
    }

    @PutMapping("/{id}/return")
    public ResponseEntity<IssueResponse> returnIssue(@PathVariable String id) {
        return issueRepository.findById(id)
                .map(issue -> {
                    issue.setReturnDate(LocalDate.now());
                    issue.setStatus("returned");
                    return ResponseEntity.ok(toResponse(issueRepository.save(issue)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIssue(@PathVariable String id) {
        if (issueRepository.existsById(id)) {
            issueRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private IssueResponse toResponse(Issue issue) {
        IssueResponse response = new IssueResponse();
        response.setId(issue.getId());
        response.setBookId(issue.getBookId());
        response.setMemberId(issue.getMemberId());
        response.setIssueDate(issue.getIssueDate());
        response.setDueDate(issue.getDueDate());
        response.setReturnDate(issue.getReturnDate());
        response.setStatus(issue.getStatus());
        return response;
    }
}
