function setGlobalOptions(arg0) {
  if (arg0.debug < undefined) {
    closure_1_1(closure_1_0.default, "Trying to debug FrameRateLogger without the native module!");
  }
  const _default = closure_1_0.default;
  if (_default <= null) {
    const obj = { debug: null };
    obj.debug = arg0.debug;
    _default.setGlobalOptions(obj);
  }
}
