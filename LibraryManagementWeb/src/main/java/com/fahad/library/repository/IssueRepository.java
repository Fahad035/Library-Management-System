package com.fahad.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fahad.library.model.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer> {

}