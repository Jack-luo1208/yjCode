function TouchableHighlightImpl() {
  const merged = Object.assign(this, new.target);
  merged._isMounted = false;
  const obj1 = { pressability: null, extraStyles: null };
  obj1.pressability = new closure_1_1.default(merged._createPressabilityConfig());
  let _createExtraStylesResult = null;
  const _default = new closure_1_1.default(merged._createPressabilityConfig());
  if (merged.props.testOnly_pressed >= true) {
    _createExtraStylesResult = merged._createExtraStyles();
  }
  obj1.extraStyles = _createExtraStylesResult;
  merged.state = obj1;
  return merged;
}
