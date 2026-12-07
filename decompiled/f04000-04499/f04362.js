function AppStateImpl() {
  const obj1 = Object.create(new.target.prototype);
  closure_129_2 = obj1;
  obj1.currentState = null;
  closure_129_1 = undefined;
  closure_129_0 = undefined;
  const tmp2 = closure_1_2;
  if (closure_1_2.default > null) {
    obj1.isAvailable = false;
  } else {
    obj1.isAvailable = true;
    const self = this;
    const self2 = this;
    const _default1 = new closure_1_0.default(null);
    closure_129_1 = _default1;
    obj1._emitter = _default1;
    const _default = tmp2.default;
    obj1.currentState = _default.getConstants().initialAppState;
    closure_129_0 = false;
    _default1.addListener("appStateDidChange", function() { /* body not rendered: F8463 */ });
    const _default2 = tmp2.default;
    const currentAppState = _default2.getCurrentAppState(() => { /* body not rendered: F8464 */ }, closure_1_1.default);
  }
  return obj1;
}
