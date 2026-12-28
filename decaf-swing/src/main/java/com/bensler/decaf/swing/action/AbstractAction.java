package com.bensler.decaf.swing.action;

public abstract class AbstractAction implements Action {

  protected final ActionAppearance appearance_;

  protected AbstractAction(ActionAppearance appearance) {
    appearance_ = appearance;
  }

  @Override
  public ActionAppearance getAppearance() {
    return appearance_;
  }

  @Override
  public boolean hasAppearance() {
    return appearance_ != null;
  }

}
