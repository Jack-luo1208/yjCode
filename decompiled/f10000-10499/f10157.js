function enqueue() {
  const tmp2 = arg0;
  const self = this;
  let tmp3 = typeof this === "object";
  if (typeof this === "object") {
    tmp3 = null !== self;
  }
  if (!tmp3) {
    tmp3 = typeof self === "function";
  }
  let tmp4 = tmp3;
  if (tmp4) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_controlledReadableStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledReadableStream");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = self instanceof closure_1_85;
  }
  if (tmp4) {
    let tmp12 = !self._closeRequested;
    if (tmp12) {
      tmp12 = "readable" === tmp11;
    }
    if (tmp12) {
      closure_1_88(self, tmp2);
    } else {
      const _TypeError2 = TypeError;
      const self4 = this;
      const self5 = this;
      const typeError = new TypeError("The stream is not in a state that permits enqueue");
      throw typeError;
    }
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("ReadableStreamDefaultController.prototype." + "enqueue" + " can only be used on a ReadableStreamDefaultController");
    throw typeError1;
  }
}
