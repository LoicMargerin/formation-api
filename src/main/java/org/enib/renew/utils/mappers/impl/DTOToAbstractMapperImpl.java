package org.enib.renew.utils.mappers.impl;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.enib.renew.business.model.Devise;
import org.enib.renew.business.model.Solde;
import org.enib.renew.dto.DeviseDTO;
import org.enib.renew.dto.SoldeDTO;
import org.enib.renew.utils.mappers.DTOToAbstractMapper;

public class DTOToAbstractMapperImpl extends DTOToAbstractMapper {

    @Override
    public Solde getFromSoldeDTO(SoldeDTO pToConvert) {
        if ( pToConvert == null ) {
            return null;
        }

        Solde solde = new Solde();

        solde.setPersonId( pToConvert.getPersonId() );
        solde.setSolde( pToConvert.getSolde()*10 );

        return solde;
    }

    @Override
    public Devise getFromDeviseDTO(DeviseDTO pToConvert) {
        if ( pToConvert == null ) {
            return null;
        }

        Devise devise = new Devise();

        devise.setCode( pToConvert.getCode() );
        devise.setLibelle( pToConvert.getLibelle()+"T" );

        return devise;
    }

    @Override
    public List<Devise> getFromDevisesListDTO(List<DeviseDTO> fromDAODevise) {
        if ( fromDAODevise == null ) {
            return null;
        }

        List<Devise> list = new ArrayList<Devise>( fromDAODevise.size() );
        for ( DeviseDTO deviseDTO : fromDAODevise ) {
            list.add( getFromDeviseDTO( deviseDTO ) );
        }

        return list;
    }
}
