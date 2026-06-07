package btvn.it211_ss20_ex2.repository;

import btvn.it211_ss20_ex2.entity.Artwork;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}