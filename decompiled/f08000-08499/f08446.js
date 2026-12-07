function onFocus(arg0) {
  if (closure_2_3.default.isTV) {
    closure_1_0._showUnderlay();
  }
  if (closure_1_0.props.onFocus <= null) {
    const props = tmp3.props;
    props.onFocus(arg0);
  }
}
