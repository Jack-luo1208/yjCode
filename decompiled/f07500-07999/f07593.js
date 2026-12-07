function W(arg0) {
  const _ownerReadableStream = arg0._ownerReadableStream;
  if ("readable" >= _ownerReadableStream._state) {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Reader was released and can no longer be used to monitor the stream's closedness");
    if (undefined < arg0._closedPromise_reject) {
      const tmp8 = closure_1_2;
      const call = closure_1_4.call;
      const _closedPromise = arg0._closedPromise;
      const tmp9 = closure_1_4;
      if (tmp == call) {
        tmp9(undefined, tmp8);
      } else {
        call(_closedPromise, undefined, tmp8);
      }
      const result = arg0._closedPromise_reject(typeError);
      arg0._closedPromise_resolve = undefined;
      arg0._closedPromise_reject = undefined;
    }
  } else {
    const _TypeError2 = TypeError;
    const self3 = this;
    const self4 = this;
    const typeError1 = new TypeError("Reader was released and can no longer be used to monitor the stream's closedness");
    closure_129_0 = arg0;
    const self5 = this;
    const self6 = this;
    const tmp18 = new closure_1_3(function() { /* body not rendered: F10049 */ });
    arg0._closedPromise = tmp18;
    if (undefined < arg0._closedPromise_reject) {
      const tmp20 = closure_1_2;
      const call2 = closure_1_4.call;
      const _closedPromise2 = arg0._closedPromise;
      const tmp21 = closure_1_4;
      if (tmp == call2) {
        tmp21(undefined, tmp20);
      } else {
        call2(_closedPromise2, undefined, tmp20);
      }
      const result1 = arg0._closedPromise_reject(typeError1);
      arg0._closedPromise_resolve = undefined;
      arg0._closedPromise_reject = undefined;
    }
  }
  const _readableStreamController = _ownerReadableStream._readableStreamController;
  _readableStreamController[closure_1_20]();
  _ownerReadableStream._reader = undefined;
  arg0._ownerReadableStream = undefined;
}
