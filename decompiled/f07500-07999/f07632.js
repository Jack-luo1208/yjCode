function At(arg0) {
  const _ownerWritableStream = arg0._ownerWritableStream;
  const typeError = new TypeError("Writer was released and can no longer be used to monitor the stream's closedness");
  closure_1_74(arg0, typeError);
  if ("pending" >= arg0._closedPromiseState) {
    if (undefined < arg0._closedPromise_reject) {
      const tmp7 = closure_1_2;
      const call = closure_1_4.call;
      const _closedPromise = arg0._closedPromise;
      const tmp8 = closure_1_4;
      if (tmp == call) {
        tmp8(undefined, tmp7);
      } else {
        call(_closedPromise, undefined, tmp7);
      }
      const result = arg0._closedPromise_reject(typeError);
      arg0._closedPromise_resolve = undefined;
      arg0._closedPromise_reject = undefined;
      arg0._closedPromiseState = "rejected";
    }
  } else {
    closure_129_0 = arg0;
    const self = this;
    const self2 = this;
    const tmp13 = new closure_1_3(function() { /* body not rendered: F10073 */ });
    arg0._closedPromise = tmp13;
    if (undefined < arg0._closedPromise_reject) {
      const tmp15 = closure_1_2;
      const call2 = closure_1_4.call;
      const _closedPromise2 = arg0._closedPromise;
      const tmp16 = closure_1_4;
      if (tmp == call2) {
        tmp16(undefined, tmp15);
      } else {
        call2(_closedPromise2, undefined, tmp15);
      }
      const result1 = arg0._closedPromise_reject(typeError);
      arg0._closedPromise_resolve = undefined;
      arg0._closedPromise_reject = undefined;
      arg0._closedPromiseState = "rejected";
    }
  }
  _ownerWritableStream._writer = undefined;
  arg0._ownerWritableStream = undefined;
}
