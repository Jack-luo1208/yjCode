function _startNativeLoop(arg0) {
  const obj = {};
  HermesBuiltin.arraySpread(obj, closure_1_1);
  obj.iterations = arg0;
  const obj2 = closure_1_0;
  if (typeof closure_2_16 !== "function") {
    const merged = Object.assign();
  }
  closure_129_1 = obj;
  const onComplete = obj.onComplete;
  obj2.stopTracking();
  if (obj.toValue instanceof closure_2_11.default) {
    const self3 = this;
    const self4 = this;
    const track = obj2.track;
    const _default = new closure_2_13.default(obj2, obj.toValue, closure_2_4.default, obj, onComplete);
    track(_default);
  } else {
    const self = this;
    const self2 = this;
    const animate = obj2.animate;
    const _default1 = new closure_2_4.default(obj);
    animate(_default1, onComplete);
  }
}
