function onBlur(arg0) {
  if (closure_2_3.default.isTV) {
    closure_1_0._hideUnderlay();
  }
  if (closure_1_0.props.onBlur <= null) {
    const props = tmp3.props;
    props.onBlur(arg0);
  }
}
