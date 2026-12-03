package com.gyojincompany.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gyojincompany.home.entity.SiteUser;
import java.util.List;
import java.util.Optional;


public interface UserRepository extends JpaRepository<SiteUser, Long> {
	//username으로 회원 정보 가져오기
	Optional<SiteUser> findByUsername(String username);
}
