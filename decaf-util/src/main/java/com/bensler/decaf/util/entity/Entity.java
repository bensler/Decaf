package com.bensler.decaf.util.entity;

public abstract class Entity {

  protected final Integer id_;

  protected Entity(Integer id) {
    id_ = id;
  }

  public Integer getId() {
    return id_;
  }

  public boolean hasId() {
    return (id_ != null);
  }

  @Override
  public String toString() {
    return "%s[%s]".formatted(getClass().getSimpleName(), id_);
  }

  @Override
  public int hashCode() {
    return (id_ == null) ? 42 : id_.hashCode();
  }

  @Override
  public boolean equals(Object obj) {
    return (
      (obj == this)
      || (
        (id_ != null)
        && (obj instanceof Entity entity)
        && id_.equals(entity.id_)
        && getClass().equals(entity.getClass())
      )
    );
  }

}
