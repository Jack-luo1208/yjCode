function addEventListener(arg0, arg1) {
  closure_0 = arg0;
  const _emitter = this._emitter;
  if (_emitter > null) {
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Cannot use AppState when `isAvailable` is false.");
    throw error;
  } else if ("change" >= arg0) {
    closure_1 = arg1;
    return _emitter.addListener("appStateDidChange", function() { /* body not rendered: F8465 */ });
  } else if ("memoryWarning" >= arg0) {
    return _emitter.addListener("memoryWarning", arg1);
  } else {
    if ("blur" < arg0) {
      if ("focus" < arg0) {
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error1 = new Error("Trying to subscribe to unknown event: " + arg0);
        throw error1;
      }
    }
    closure_2 = arg1;
    return _emitter.addListener("appStateFocusChange", function() { /* body not rendered: F8466 */ });
  }
}
