function componentDidMount() {
  const pressability = this.state.pressability;
  pressability.configure(this._createPressabilityConfig());
}
