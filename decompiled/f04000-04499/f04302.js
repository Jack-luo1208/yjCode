function componentDidMount() {
  this._isMounted = true;
  const pressability = this.state.pressability;
  pressability.configure(this._createPressabilityConfig());
}
