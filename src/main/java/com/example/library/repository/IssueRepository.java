package com.example.library.repository;

import com.example.library.model.Issue;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IssueRepository extends MongoRepository<Issue, String> {
	List<Issue> findByMemberId(String memberId);
	List<Issue> findByBookId(String bookId);
	List<Issue> findByStatus(String status);
}
