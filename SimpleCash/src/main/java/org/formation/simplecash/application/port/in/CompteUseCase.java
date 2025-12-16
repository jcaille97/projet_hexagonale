package org.formation.simplecash.application.port.in;

import java.math.BigDecimal;

public interface CompteUseCase {
    BigDecimal recupererSoldeCompteCourant(Long idCompteCourant);

    BigDecimal recupererSoldeCompteEpargne(Long idCompteEpargne);

    void crediterCompteCourant(Long idCompteCourant, BigDecimal montant);

    void debiterCompteCourant(Long idCompteCourant, BigDecimal montant);

    void crediterCompteEpargne(Long idCompteEpargne, BigDecimal montant);

    void debiterCompteEpargne(Long idCompteEpargne, BigDecimal montant);

    void virementCourantVersCourant(Long idSource, Long idDestination, BigDecimal montant);
}
