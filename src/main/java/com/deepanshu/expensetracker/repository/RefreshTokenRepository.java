package com.deepanshu.expensetracker.repository;

import org.springframework.stereotype.Repository;

import com.deepanshu.expensetracker.Entity.RefreshToken;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

@Repository
public interface RefreshTokenRepository extends CrudRepository<RefreshToken,Integer> {
    Optional<RefreshToken> findByToken(String token);
    
}
