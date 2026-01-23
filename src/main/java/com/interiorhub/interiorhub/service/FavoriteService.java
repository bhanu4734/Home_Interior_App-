package com.interiorhub.interiorhub.service;

import com.interiorhub.interiorhub.entity.Favorite;
import com.interiorhub.interiorhub.repository.FavoriteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepo;

    public Favorite save(Favorite favorite) {
        return favoriteRepo.save(favorite);
    }

    public List<Favorite> getByUser(Long userId) {
        return favoriteRepo.findByUserUserId(userId);
    }
}