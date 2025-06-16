package br.com.brazBaker.api.padeiro;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PadeiroRepository extends JpaRepository<Padeiro,Long> {

}
