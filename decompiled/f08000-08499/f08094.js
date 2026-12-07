function onPressIn(arg0) {
  const result = closure_1_0._dispatchHotspotUpdate(arg0);
  const result1 = closure_1_0._dispatchPressedStateChange(true);
  const tmp = closure_1_0;
  if (closure_1_0.props.onPressIn <= null) {
    const props = tmp.props;
    props.onPressIn(arg0);
  }
}
