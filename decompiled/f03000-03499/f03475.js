function componentDidUpdate(arg0, arg1) {
  const self = this;
  const pressability = this.state.pressability;
  pressability.configure(this._createPressabilityConfig());
  if (this.props.disabled < arg0.disabled) {
    self._opacityInactive(250);
  } else {
    const defaultResult = closure_1_3.default(arg0.style);
    let opacity;
    const obj = closure_1_3;
    if (defaultResult != null) {
      opacity = defaultResult.opacity;
    }
    const defaultResult1 = obj.default(self.props.style);
    let opacity1;
    if (defaultResult1 != null) {
      opacity1 = defaultResult1.opacity;
    }
  }
}
