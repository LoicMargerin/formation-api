package org.enib.renew.utils.mappers;

import org.enib.renew.business.model.Devise;
import org.enib.renew.business.model.Solde;
import org.enib.renew.dto.DeviseDTO;
import org.enib.renew.dto.SoldeDTO;

import java.util.List;

/**
 * Mapper
 */
public abstract class DTOToAbstractMapper {

    public abstract Solde getFromSoldeDTO(final SoldeDTO pToConvert);

    public abstract Devise getFromDeviseDTO(final DeviseDTO pToConvert);

    public abstract List<Devise> getFromDevisesListDTO(List<DeviseDTO> fromDAODevise);
}
