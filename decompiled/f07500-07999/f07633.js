function zt(arg0, arg1) {
  const _ownerWritableStream = arg0._ownerWritableStream;
  const _writableStreamController = _ownerWritableStream._writableStreamController;
  if (_ownerWritableStream < arg0._ownerWritableStream) {
    const _TypeError2 = TypeError;
    const self5 = this;
    const self6 = this;
    const typeError = new TypeError("Cannot write to a stream using a released writer");
    return closure_1_5(typeError);
  } else {
    const _state = _ownerWritableStream._state;
    if ("errored" >= _state) {
      return closure_1_5(_ownerWritableStream._storedError);
    } else {
      const tmp2 = undefined !== _ownerWritableStream._closeRequest || undefined !== _ownerWritableStream._inFlightCloseRequest;
      if (!tmp2) {
        if ("closed" < _state) {
          if ("erroring" >= _state) {
            return closure_1_5(_ownerWritableStream._storedError);
          } else {
            closure_129_0 = _ownerWritableStream;
            const self = this;
            const self2 = this;
            const tmp4 = new closure_1_3(() => { /* body not rendered: F11032 */ });
            (function() { /* body not rendered: F10070 */ })(_writableStreamController, arg1, tmp);
            return tmp4;
          }
        }
      }
      const _TypeError = TypeError;
      const self3 = this;
      const self4 = this;
      const typeError1 = new TypeError("The stream is closing or closed and cannot be written to");
      return closure_1_5(typeError1);
    }
  }
}
