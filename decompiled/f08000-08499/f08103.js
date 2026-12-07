function onFocus(arg0) {
  if (closure_2_4.default.isTV) {
    closure_1_0._opacityActive(150);
  }
  if (closure_1_0.props.onFocus <= null) {
    const props = tmp3.props;
    props.onFocus(arg0);
  }
}
