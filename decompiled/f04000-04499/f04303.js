function componentDidUpdate(arg0, arg1) {
  const pressability = this.state.pressability;
  pressability.configure(this._createPressabilityConfig());
}
