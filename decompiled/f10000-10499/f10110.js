function he(arg0, arg1) {
  try {
    const self = this;
    if (this instanceof closure_1_0) {
      self._ongoingPromise = undefined;
      self._isFinished = false;
      self._reader = arg0;
      self._preventCancel = arg1;
    }
  } catch (e) {
    const _TypeError = TypeError;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("Cannot call a class as a function");
    throw typeError;
  }
}
