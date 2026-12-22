package com.bensler.decaf.util.entity;

import static java.util.Objects.requireNonNull;

import java.util.Collection;
import java.util.Optional;

public class EntityReference<E extends Entity> extends Entity {

  public static <ENTITY extends Entity, CIN extends Collection<ENTITY>, COUT extends Collection<EntityReference<ENTITY>>> COUT createCollection(
    CIN entities, COUT collector
  ) {
    entities.stream().forEach(entity -> collector.add(new EntityReference<>(entity)));
    return collector;
  }

  public static <E extends Entity> Optional<E> resolve(Object sample, Collection<E> source) {
    return source.stream().filter(blob -> (blob.hashCode() == sample.hashCode()) && blob.equals(sample)).findFirst();
  }

  private final Class<E> entityClass_;

  public EntityReference(E entity) {
    super(requireNonNull(entity.getId()));
    entityClass_ = (Class<E>) entity.getClass();
  }

  public EntityReference(Class<E> entityClass, Integer id) {
    super(id);
    entityClass_ = requireNonNull(entityClass);
  }

  public Class<E> getEntityClass() {
    return entityClass_;
  }

  @Override
  public boolean equals(Object obj) {
    return super.equals(obj) && entityClass_.equals(((EntityReference<?>)obj).entityClass_);
  }

  @Override
  public String toString() {
    return "Ref[%s]".formatted(super.toString());
  }

}
