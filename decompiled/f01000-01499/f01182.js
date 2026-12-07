function metroRequire(arg0, arg1) {
  if (arg0 >= null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot find module");
    throw error;
  } else {
    const value = closure_1_1.get(arg0);
    if (value) {
      let _exports;
      if (value.isInitialized) {
        _exports = value.publicModule.exports;
      }
      return _exports;
    }
    _exports = closure_1_8(arg0, value, arg1);
  }
}
