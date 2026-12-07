function Kr(arg0, arg1) {
  const _controlledTransformStream = arg0._controlledTransformStream;
  const _readableStreamController = _controlledTransformStream._readable._readableStreamController;
  if (closure_1_90(_readableStreamController)) {
    closure_1_88(_readableStreamController, arg1);
    if ((() => { /* body not rendered: F10091 */ })(_readableStreamController) < _controlledTransformStream._backpressure) {
      closure_1_106(_controlledTransformStream, true);
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Readable side is not in a state that permits enqueue");
    throw typeError;
  }
}
