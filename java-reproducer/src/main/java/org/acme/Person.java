package org.acme;

import io.quarkus.hibernate.panache.WithId;
import jakarta.persistence.Entity;

/**
 * Reproducer for https://github.com/quarkusio/quarkus/issues/54384
 * <p>
 * In Java: Hibernate must correctly resolve the generic type parameter
 * {@code IdType → UUID} from {@link WithId.AutoUUID} and pick the UUID
 * generation strategy (not a sequence strategy).
 */
@Entity
public class Person extends WithId.AutoUUID {

    public String name;
}
