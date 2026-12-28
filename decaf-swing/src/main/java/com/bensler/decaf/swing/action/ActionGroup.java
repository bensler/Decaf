package com.bensler.decaf.swing.action;

import static java.util.function.Predicate.not;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import javax.swing.JButton;
import javax.swing.JMenu;
import javax.swing.JPopupMenu;

import com.bensler.decaf.swing.action.FocusedComponentActionController.Selection;
import com.bensler.decaf.util.Pair;

public class ActionGroup extends AbstractAction {

  private final List<Action> actions_;

  public ActionGroup(Action... actions) {
    this(null, actions);
  }

  public ActionGroup(ActionAppearance appearance, Action... actions) {
    super(appearance);
    actions_= Arrays.asList(actions);
  }

  public boolean isEmpty() {
    return actions_.isEmpty();
  }

  @Override
  public void createToolbarComponent(FocusedComponentActionController ctrl, ToolbarComponentCollector collector) {
    if (hasAppearance()) {
      final JButton button = appearance_.createToolbarButton();

      button.addActionListener(_ -> createToolbarPopupmenu(button, ctrl));
      collector.add(new Pair<>(button, this));
    } else {
      actions_.forEach(action -> action.createToolbarComponent(ctrl, collector));
    }
    collector.add(new Pair<>(null, this));
  }

  private void createToolbarPopupmenu(JButton button, FocusedComponentActionController ctrl) {
    final MenuItemCollector menuCollector = new MenuItemCollector();
    final ActionStateMap states = ctrl.computeStates(this);

    states.resetPrimaryAction();
    actions_.forEach(action -> {
      action.createMenuItem(menuCollector, ctrl::getCurrentSelection, states);
    });
    if (!menuCollector.isEmpty()) {
      menuCollector.populatePopupMenu().show(button, 20, 20);
    }
  }

  @Override
  public void computeState(Selection entities, ActionStateMap target) {
    actions_.forEach(action -> action.computeState(entities, target));
    target.put(this, actions_.stream().anyMatch(target::isEnabled));
  }

  public Optional<JPopupMenu> createPopupmenu(List<?> selection, ActionStateMap states) {
    return Optional.of(createMenuItem(new MenuItemCollector(), () -> selection, states))
      .filter(not(MenuItemCollector::isEmpty))
      .map(lCollector -> lCollector.populatePopupMenu());
  }

  @Override
  public MenuItemCollector createMenuItem(MenuItemCollector collector, Supplier<List<?>> selectionSupplier, ActionStateMap states) {
    if (appearance_ != null) {
      final JMenu menu = appearance_.createMenu();

      addChildActions(actions_, new MenuItemCollector(collector.componentCollector_), selectionSupplier, states).populateMenu(menu);
      collector.add(this, Optional.of(menu));
    } else {
      collector.add(Optional.empty());
      addChildActions(actions_, collector, selectionSupplier, states);
      collector.add(Optional.empty());
    }
    return collector;
  }

  protected MenuItemCollector addChildActions(List<? extends Action> actions, MenuItemCollector collector, Supplier<List<?>> selectionSupplier, ActionStateMap states) {
    actions.forEach(action -> action.createMenuItem(collector, selectionSupplier, states));
    return collector;
  }

  @Override
  public Optional<UiAction> isEntityAction() {
    return Optional.empty();
  }

}
