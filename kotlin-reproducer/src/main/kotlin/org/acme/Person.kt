package org.acme

import io.quarkus.hibernate.panache.WithId
import jakarta.persistence.Entity

/**
 * Reproducer for https://github.com/quarkusio/quarkus/issues/54384
 *
 * In Kotlin, Hibernate cannot resolve the generic type parameter `IdType → UUID`
 * from [WithId.AutoUUID] during annotation processing, so `GenerationType.AUTO`
 * falls through to a sequence strategy instead of the UUID strategy, causing:
 * ```
 * IdentifierGenerationException: Unknown integral data type for ids: java.util.UUID
 * ```
 */
@Entity
class Person : WithId.AutoUUID() {
    lateinit var name: String
}
