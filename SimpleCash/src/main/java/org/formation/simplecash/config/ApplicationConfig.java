package org.formation.simplecash.config;

import org.formation.simplecash.application.port.in.ClientUseCase;
import org.formation.simplecash.application.port.in.CompteUseCase;
import org.formation.simplecash.application.port.in.ConseillerUseCase;
import org.formation.simplecash.application.port.out.ClientPersistencePort;
import org.formation.simplecash.application.port.out.ComptePersistencePort;
import org.formation.simplecash.application.port.out.ConseillerPersistencePort;
import org.formation.simplecash.application.service.ClientApplicationService;
import org.formation.simplecash.application.service.ClientMapper;
import org.formation.simplecash.application.service.CompteApplicationService;
import org.formation.simplecash.application.service.ConseillerApplicationService;
import org.formation.simplecash.application.service.ConseillerMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public ClientUseCase clientUseCase(ClientPersistencePort clientPersistencePort,
                                       ConseillerPersistencePort conseillerPersistencePort,
                                       ClientMapper clientMapper) {
        return new ClientApplicationService(clientPersistencePort, conseillerPersistencePort, clientMapper);
    }

    @Bean
    public ConseillerUseCase conseillerUseCase(ConseillerPersistencePort conseillerPersistencePort,
                                               ClientPersistencePort clientPersistencePort,
                                               ConseillerMapper conseillerMapper,
                                               ClientMapper clientMapper) {
        return new ConseillerApplicationService(conseillerPersistencePort, clientPersistencePort, conseillerMapper, clientMapper);
    }

    @Bean
    public CompteUseCase compteUseCase(ComptePersistencePort comptePersistencePort) {
        return new CompteApplicationService(comptePersistencePort);
    }
}
