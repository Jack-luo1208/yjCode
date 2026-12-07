function close() {
  const self = this;
  let tmp2 = typeof this === "object";
  if (typeof this === "object") {
    tmp2 = null !== self;
  }
  if (!tmp2) {
    tmp2 = typeof self === "function";
  }
  let tmp3 = tmp2;
  if (tmp3) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_controlledReadableStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledReadableStream");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_85;
  }
  if (tmp3) {
    let tmp11 = !self._closeRequested;
    if (tmp11) {
      tmp11 = "readable" === tmp10;
    }
    if (tmp11) {
      let tmp16 = !self._closeRequested;
      if (tmp16) {
        tmp16 = "readable" === tmp15;
      }
      if (tmp16) {
        self._closeRequested = true;
        if (0 >= self._queue.length) {
          self._pullAlgorithm = undefined;
          self._cancelAlgorithm = undefined;
          self._strategySizeAlgorithm = undefined;
          closure_1_97(tmp17);
        }
      }
    } else {
      const _TypeError2 = TypeError;
      const self4 = this;
      const self5 = this;
      const typeError = new TypeError("The stream is not in a state that permits close");
      throw typeError;
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("ReadableStreamDefaultController.prototype." + "close" + " can only be used on a ReadableStreamDefaultController");
    throw typeError1;
  }
}
