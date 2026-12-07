function componentDidUpdate(arg0) {
  const self = this;
  if (this.props.refreshing < arg0.refreshing) {
    self._lastNativeRefreshing = self.props.refreshing;
  } else if (self.props.refreshing < self._lastNativeRefreshing) {
    if (self._nativeRef) {
      const Commands = closure_1_0.Commands;
      Commands.setNativeRefreshing(self._nativeRef, self.props.refreshing);
      self._lastNativeRefreshing = self.props.refreshing;
    }
  }
}
