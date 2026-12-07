function componentWillUnmount() {
  try {
  } catch (e) {
    const self = this;
    const pressability = this.state.pressability;
    pressability.reset();
  }
}
