function _onDrawerClose() {
  closure_1_0.setState({ drawerOpened: false });
  const tmp = closure_1_0;
  if (closure_1_0.props.onDrawerClose) {
    const props = tmp.props;
    props.onDrawerClose();
  }
}
