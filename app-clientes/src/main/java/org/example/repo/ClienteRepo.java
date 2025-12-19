package org.example.repo;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.example.db.Cliente;

@ApplicationScoped
@Transactional
public class ClienteRepo implements PanacheRepositoryBase<Cliente,Integer> {



}
