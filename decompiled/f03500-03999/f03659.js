function stopAnimation(arg0) {
  const self = this;
  const x = this.x;
  x.stopAnimation();
  const y = this.y;
  y.stopAnimation();
  if (arg0) {
    arg0(self.__getValue());
  }
}
