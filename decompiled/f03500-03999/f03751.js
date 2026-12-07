function stopAnimation(arg0) {
  const self = this;
  const r = this.r;
  r.stopAnimation();
  const g = this.g;
  g.stopAnimation();
  const b = this.b;
  b.stopAnimation();
  const a = this.a;
  a.stopAnimation();
  if (arg0) {
    arg0(self.__getValue());
  }
}
