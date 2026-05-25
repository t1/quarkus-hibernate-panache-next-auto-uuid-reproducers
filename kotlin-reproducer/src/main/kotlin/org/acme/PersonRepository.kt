package org.acme

import io.quarkus.hibernate.panache.PanacheRepository
import jakarta.enterprise.context.ApplicationScoped
import java.util.UUID

@ApplicationScoped
class PersonRepository : PanacheRepository.Managed<Person, UUID>
