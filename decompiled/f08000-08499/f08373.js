function _onLayout(arg0) {
  closure_1_8(arg0.nativeEvent.layout.y);
  closure_1_10(arg0.nativeEvent.layout.height);
  closure_1_6(true);
  closure_1_0.onLayout(arg0);
  const Children = closure_2_4.Children;
  const onlyResult = Children.only(closure_1_0.children);
  if (onlyResult.props.onLayout) {
    const props = onlyResult.props;
    props.onLayout(arg0);
  }
}
