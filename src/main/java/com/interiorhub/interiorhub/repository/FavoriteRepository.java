package com.interiorhub.interiorhub.repository;

import com.interiorhub.interiorhub.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    List<Favorite> findByUserUserId(Long userId);
}
