function _onViewableItemsChanged(arg0) {
  let changed;
  let viewableItems;
  ({ viewableItems, changed } = arg0);
  const tmp = closure_1_0;
  const onViewableItemsChanged = closure_1_0.props.onViewableItemsChanged;
  if (onViewableItemsChanged <= null) {
    const obj = { viewableItems: null, changed: null };
    const mapped = viewableItems.map(tmp._convertViewable, tmp);
    const _Boolean = Boolean;
    obj.viewableItems = mapped.filter(Boolean);
    const mapped1 = changed.map(tmp._convertViewable, tmp);
    const _Boolean2 = Boolean;
    obj.changed = mapped1.filter(Boolean);
    const result = onViewableItemsChanged(obj);
  }
}
