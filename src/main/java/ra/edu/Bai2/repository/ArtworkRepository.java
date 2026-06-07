package ra.edu.Bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.Bai2.entity.Artwork;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}
