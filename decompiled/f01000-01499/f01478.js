function dispatchEvent(arg0) {
  if (arg0 instanceof closure_1_2.default) {
    if (arg0[closure_1_13]) {
      const _Error = Error;
      const self4 = this;
      const self5 = this;
      const error = new Error("Failed to execute 'dispatchEvent' on 'EventTarget': The event is already being dispatched.");
      throw error;
    } else {
      const self3 = this;
      closure_1_3.setIsTrusted(arg0, false);
      closure_1_6(this, arg0, false);
      return !arg0.defaultPrevented;
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Failed to execute 'dispatchEvent' on 'EventTarget': parameter 1 is not of type 'Event'.");
    throw typeError;
  }
}
