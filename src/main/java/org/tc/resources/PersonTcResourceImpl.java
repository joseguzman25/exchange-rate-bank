package org.tc.resources;

import org.tc.dto.TcDto;
import org.tc.entities.PersonTcEntity;
import org.tc.repository.PersonTcRepository;
import org.tc.services.TcServiceImpl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.BadRequestException;
import lombok.AllArgsConstructor;

@Transactional
@ApplicationScoped
@AllArgsConstructor
public class PersonTcResourceImpl implements PersonTcResource {

    @Inject
    PersonTcRepository personTcRepository;

    private TcServiceImpl tcService;

    @Override
    public TcDto findTcByDni(@Valid PersonTcEntity personTcEntity) {
        String dateNow = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        personTcEntity.date = dateNow;
        
        int attemp = personTcRepository.find("dni = ?1 and date = ?2", personTcEntity.dni, dateNow).list().size();

        if (attemp >= 10) throw new BadRequestException("Superaste limite de intentos");
        
        personTcRepository.persist(personTcEntity);

        return tcService.getTcByDay();
    }
}
