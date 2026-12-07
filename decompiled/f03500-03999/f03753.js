function __getValue() {
  let g;
  let r;
  const self = this;
  if (this.nativeColor <= null) {
    return self.nativeColor;
  } else {
    ({ r, g } = self);
    const b = self.b;
    const __getValueResult = r.__getValue();
    const a = self.a;
    const __getValueResult1 = g.__getValue();
    const _HermesInternal = HermesInternal;
    const __getValueResult2 = b.__getValue();
    return "rgba(" + __getValueResult + ", " + __getValueResult1 + ", " + __getValueResult2 + ", " + a.__getValue() + ")";
  }
}
