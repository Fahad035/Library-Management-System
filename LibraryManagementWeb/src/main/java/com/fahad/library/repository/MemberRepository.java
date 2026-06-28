package com.fahad.library.repository;

import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.fahad.library.model.Member;


public interface MemberRepository extends JpaRepository<Member, Integer> {

	@Nullable
	Object findByNameContainingIgnoreCase(String keyword);

}