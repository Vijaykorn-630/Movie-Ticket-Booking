package com.vcube.MovieApplicatioapp01.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.MovieApplicatioapp01.entity.Movie;

@Repository
public interface Movierepo extends JpaRepository<Movie, Integer> {

}
