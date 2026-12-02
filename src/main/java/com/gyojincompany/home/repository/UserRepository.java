package com.gyojincompany.home.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gyojincompany.home.entity.SiteUser;

public interface UserRepository extends JpaRepository<SiteUser, Long> {

}
