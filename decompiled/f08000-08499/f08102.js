function onBlur(arg0) {
  if (closure_2_4.default.isTV) {
    closure_1_0._opacityInactive(250);
  }
  if (closure_1_0.props.onBlur <= null) {
    const props = tmp3.props;
    props.onBlur(arg0);
  }
}
