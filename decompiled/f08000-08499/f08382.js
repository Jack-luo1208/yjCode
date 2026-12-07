function _onDrawerStateChanged(arg0) {
  if (closure_1_0.props.onDrawerStateChanged) {
    const props = tmp.props;
    props.onDrawerStateChanged(closure_2_7[arg0.nativeEvent.drawerState]);
  }
}
