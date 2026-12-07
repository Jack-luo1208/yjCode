function _handleScroll(arg0) {
  let tmp;
  try {
    tmp = closure_1_0;
    closure_1_0._observedScrollSinceBecomingResponder = true;
  } catch (e) {
    if (tmp.props.onScroll) {
      const props = tmp.props;
      props.onScroll(arg0);
    }
  }
}
