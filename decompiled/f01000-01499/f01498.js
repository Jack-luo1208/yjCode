function preventDefault() {
  const self = this;
  if (this._cancelable) {
    if (closure_1_0.getInPassiveListenerFlag(self)) {
      const _console = console;
      const _Error = Error;
      const self2 = this;
      const self3 = this;
      const error1 = new Error("Unable to preventDefault inside passive event listener invocation.");
      error(error1);
    } else {
      self._defaultPrevented = true;
    }
  }
}
