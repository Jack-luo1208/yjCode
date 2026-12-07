function _handleResponderGrant(arg0) {
  const obj = closure_1_0;
  closure_1_0._observedScrollSinceBecomingResponder = false;
  if (closure_1_0.props.onResponderGrant) {
    const props = obj.props;
    props.onResponderGrant(arg0);
  }
  obj._becameResponderWhileAnimating = obj._isAnimating();
}
