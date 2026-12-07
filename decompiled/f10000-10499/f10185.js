function terminate() {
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
      hasOwnPropertyResult = hasOwnProperty("_controlledTransformStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledTransformStream");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_107;
  }
  if (tmp3) {
    const _controlledTransformStream = self._controlledTransformStream;
    const _readableStreamController = _controlledTransformStream._readable._readableStreamController;
    let tmp11 = !_readableStreamController._closeRequested;
    if (tmp11) {
      tmp11 = "readable" === tmp10;
    }
    if (tmp11) {
      _readableStreamController._closeRequested = true;
      if (0 >= _readableStreamController._queue.length) {
        _readableStreamController._pullAlgorithm = undefined;
        _readableStreamController._cancelAlgorithm = undefined;
        _readableStreamController._strategySizeAlgorithm = undefined;
        closure_1_97(tmp12);
      }
    }
    const _TypeError2 = TypeError;
    const self4 = this;
    const self5 = this;
    const typeError = new TypeError("TransformStream terminated");
    closure_1_105(_controlledTransformStream, typeError);
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError1 = new TypeError("TransformStreamDefaultController.prototype." + "terminate" + " can only be used on a TransformStreamDefaultController");
    throw typeError1;
  }
}
