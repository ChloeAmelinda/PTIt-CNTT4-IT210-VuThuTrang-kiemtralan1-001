package ss15.kiemtra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ss15.kiemtra.model.Artwork;

import java.util.List;

public interface IArtistRepository extends JpaRepository<Artwork,Long> {
    List<Artwork> getList();
}
