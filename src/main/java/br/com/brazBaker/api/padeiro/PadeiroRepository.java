package br.com.brazBaker.api.padeiro;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PadeiroRepository extends JpaRepository<Padeiro,Long> {
    Page<Padeiro> findAllByAtivoTrue(Pageable paginacao);
}
