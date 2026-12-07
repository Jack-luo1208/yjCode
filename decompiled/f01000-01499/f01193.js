function requireUnguarded(arg0, arg1) {
  const value = closure_1_1.get(arg0);
  if (value) {
    let _exports;
    if (value.isInitialized) {
      _exports = value.publicModule.exports;
    }
    return _exports;
  }
  _exports = closure_1_13(arg0, value, arg1);
}
