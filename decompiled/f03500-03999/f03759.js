function __getNativeConfig() {
  const obj = { type: "color", r: null, g: null, b: null, a: null, nativeColor: this.nativeColor, debugID: this.__getDebugID() };
  const r = this.r;
  obj.r = r.__getNativeTag();
  const g = this.g;
  obj.g = g.__getNativeTag();
  const b = this.b;
  obj.b = b.__getNativeTag();
  const a = this.a;
  obj.a = a.__getNativeTag();
  return obj;
}
