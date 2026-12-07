function lazifyViewManagerConfig(arg0) {
  let _default;
  try {
    const tmp = closure_9;
    if (!tmp) {
      _default = closure_1.default;
    }
    const tmp5 = closure_8[arg0];
    closure_0 = tmp5;
    closure_6[arg0] = tmp5;
    if (tmp5.Manager) {
      const obj = { get: null };
      obj.get = function get() { /* body not rendered: F7764 */ };
      closure_4(tmp5, "Constants", obj);
      const obj1 = { get: null };
      obj1.get = function get() { /* body not rendered: F7765 */ };
      closure_4(tmp5, "Commands", obj1);
    }
  } catch (e) {
    closure_8 = _default.getConstants();
    closure_9 = true;
  }
}
