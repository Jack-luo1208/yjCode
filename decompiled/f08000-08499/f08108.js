function start(arg0) {
  const obj = closure_1_0;
  const tmp = closure_1_1;
  if (typeof closure_2_16 !== "function") {
    const merged = Object.assign();
  }
  let fn = arg0;
  closure_129_0 = arg0;
  closure_129_1 = tmp;
  if (arg0) {
    if (tmp.onComplete) {
      fn = function() { /* body not rendered: F8107 */ };
    }
    obj.stopTracking();
    if (tmp.toValue instanceof closure_2_11.default) {
      const self3 = this;
      const self4 = this;
      const track = obj.track;
      const _default = new closure_2_13.default(obj, tmp.toValue, closure_2_3.default, tmp, fn);
      track(_default);
    } else {
      const self = this;
      const self2 = this;
      const animate = obj.animate;
      const _default1 = new closure_2_3.default(tmp);
      animate(_default1, fn);
    }
  }
  if (!fn) {
    fn = tmp.onComplete;
  }
}
