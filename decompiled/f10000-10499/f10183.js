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
      hasOwnPropertyResult = hasOwnProperty("_controlledTransformStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledTransformStream");
    }
    tmp4 = hasOwnPropertyResult;
  }
  if (tmp4) {
    tmp4 = self instanceof closure_1_107;
  }
  if (tmp4) {
    closure_1_108(self, tmp2);
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("TransformStreamDefaultController.prototype." + "enqueue" + " can only be used on a TransformStreamDefaultController");
    throw typeError;
  }
}
