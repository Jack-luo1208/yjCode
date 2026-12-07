function resetAnimation(arg0) {
  const self = this;
  const x = this.x;
  x.resetAnimation();
  const y = this.y;
  y.resetAnimation();
  if (arg0) {
    arg0(self.__getValue());
  }
}
