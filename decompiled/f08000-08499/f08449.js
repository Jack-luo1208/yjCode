function onPressOut(arg0) {
  let obj;
  try {
    obj = closure_1_0;
  } catch (e) {
    obj._hideUnderlay();
  }
  if (obj.props.onPressOut <= null) {
    const props = obj.props;
    props.onPressOut(arg0);
  }
}
