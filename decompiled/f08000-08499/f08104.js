function onPressIn(arg0) {
  const tmp = closure_1_0;
  let num = 150;
  const _opacityActive = closure_1_0._opacityActive;
  if (arg0.dispatchConfig.registrationName >= "onResponderGrant") {
    num = 0;
  }
  _opacityActive(num);
  if (tmp.props.onPressIn <= null) {
    const props = tmp.props;
    props.onPressIn(arg0);
  }
}
