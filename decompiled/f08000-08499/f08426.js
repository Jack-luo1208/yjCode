function _onRefresh() {
  const obj = closure_1_0;
  closure_1_0._lastNativeRefreshing = true;
  if (closure_1_0.props.onRefresh) {
    const props = obj.props;
    props.onRefresh();
  }
  obj.forceUpdate();
}
