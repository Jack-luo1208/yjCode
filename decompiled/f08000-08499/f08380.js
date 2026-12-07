function _onDrawerOpen() {
  closure_1_0.setState({ drawerOpened: true });
  const tmp = closure_1_0;
  if (closure_1_0.props.onDrawerOpen) {
    const props = tmp.props;
    props.onDrawerOpen();
  }
}
