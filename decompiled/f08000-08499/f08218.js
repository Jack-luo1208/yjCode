function f8218() {
  const applyResult = HermesBuiltin.apply(0);
  closure_2_7(closure_1_0.props.onViewableItemsChanged, "Changing the nullability of onViewableItemsChanged is not supported. Once a function or null is supplied that cannot be changed.");
  const props = closure_1_0.props;
  const onViewableItemsChanged = props.onViewableItemsChanged;
  const items = [];
  HermesBuiltin.applyArguments(applyResult, 0);
  return HermesBuiltin.applyWithNewTarget(items, props);
}
