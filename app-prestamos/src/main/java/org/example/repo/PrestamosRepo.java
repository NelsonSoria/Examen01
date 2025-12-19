package org.example.repo;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.example.db.Prestamo;

@ApplicationScoped
@Transactional
public class PrestamosRepo implements PanacheRepositoryBase<Prestamo,Integer> {
}
