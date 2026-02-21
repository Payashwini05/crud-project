
package com.example.crud.repository;

import com.example.crud.entity.Token;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenRepository extends JpaRepository<Token, Long> {


    Token findByToken(String token);
}
