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
    const self = this;
    const self2 = this;
    const animate = obj.animate;
    const _default = new closure_2_2.default(tmp);
    animate(_default, fn);
  }
  if (!fn) {
    fn = tmp.onComplete;
  }
}
