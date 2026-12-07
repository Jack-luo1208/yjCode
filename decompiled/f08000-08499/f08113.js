function start(arg0, arg1) {
  const obj = closure_1_0;
  const obj1 = {};
  HermesBuiltin.arraySpread(obj1, closure_1_1);
  obj1.isLooping = arg1;
  if (typeof closure_2_16 !== "function") {
    const merged = Object.assign();
  }
  let fn = arg0;
  closure_129_0 = arg0;
  closure_129_1 = obj1;
  if (arg0) {
    if (obj1.onComplete) {
      fn = function() { /* body not rendered: F8107 */ };
    }
    obj.stopTracking();
    if (obj1.toValue instanceof closure_2_11.default) {
      const self3 = this;
      const self4 = this;
      const track = obj.track;
      const _default = new closure_2_13.default(obj, obj1.toValue, closure_2_4.default, obj1, fn);
      track(_default);
    } else {
      const self = this;
      const self2 = this;
      const animate = obj.animate;
      const _default1 = new closure_2_4.default(obj1);
      animate(_default1, fn);
    }
  }
  if (!fn) {
    fn = obj1.onComplete;
  }
}
