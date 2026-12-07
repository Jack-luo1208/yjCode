function componentWillUnmount() {
  const pressability = this.state.pressability;
  pressability.reset();
  const anim = this.state.anim;
  anim.resetAnimation();
}
