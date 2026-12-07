function resetAnimation(arg0) {
  const self = this;
  const r = this.r;
  r.resetAnimation();
  const g = this.g;
  g.resetAnimation();
  const b = this.b;
  b.resetAnimation();
  const a = this.a;
  a.resetAnimation();
  if (arg0) {
    arg0(self.__getValue());
  }
}
