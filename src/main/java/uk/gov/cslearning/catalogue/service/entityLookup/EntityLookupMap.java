package uk.gov.cslearning.catalogue.service.entityLookup;

import uk.gov.cslearning.catalogue.domain.LookupEntity;
import uk.gov.cslearning.catalogue.exception.NotFoundException;

import java.util.*;
import java.util.stream.Collectors;

public class EntityLookupMap<T extends LookupEntity> extends HashMap<String, T> {

    public EntityLookupMap(Map<? extends String, ? extends T> m) {
        super(m);
    }

    T getEntity(String entityName) {
        return Optional.ofNullable(get(entityName.toLowerCase(Locale.ROOT)))
                .orElseThrow(() -> new NotFoundException(String.format("Lookup entity with name \"%s\" was not found", entityName)));
    }

    public static <T extends LookupEntity> EntityLookupMap<T> getInstance(Collection<T> entities) {
        return new EntityLookupMap<>(entities.stream().collect(Collectors.toMap(ent -> ent.getName().toLowerCase(Locale.ROOT), cs -> cs)));
    }

}
