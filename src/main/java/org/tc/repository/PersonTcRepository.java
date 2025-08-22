package org.tc.repository;

import jakarta.enterprise.context.ApplicationScoped;
import org.tc.entities.PersonTcEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

@ApplicationScoped
public class PersonTcRepository implements PanacheRepository<PersonTcEntity> {

}
