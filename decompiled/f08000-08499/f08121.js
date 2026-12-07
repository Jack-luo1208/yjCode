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
  const animate = obj2.animate;
  const _default = new closure_2_2.default(obj);
  animate(_default, onComplete);
}
