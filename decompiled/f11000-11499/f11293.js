function p() {
  const tmp2 = closure_6;
  let flag = typeof closure_6 === "object";
  if (typeof closure_6 === "object") {
    flag = true;
  }
  if (!flag) {
    flag = typeof tmp2 === "function";
  }
  let tmp3 = flag;
  if (tmp3) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_readIntoRequests");
    } else {
      hasOwnPropertyResult = call(tmp2, "_readIntoRequests");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = tmp2 instanceof closure_1_60;
  }
  if (tmp3) {
    let tmp13Result;
    closure_1_22(closure_6);
    const self = this;
    closure_1_29(closure_0);
    closure_6 = this;
    closure_0 = this;
    const fn = () => { /* body not rendered: F11310 */ };
    const tmp13 = closure_1_4;
    const call2 = closure_1_4.call;
    const _closedPromise = this._closedPromise;
    if (tmp == call2) {
      tmp13Result = tmp13(undefined, fn);
    } else {
      tmp13Result = call2(_closedPromise, undefined, fn);
    }
    const tmp15 = closure_1_2;
    const call3 = tmp13.call;
    if (tmp == call3) {
      tmp13(undefined, tmp15);
    } else {
      call3(tmp13Result, undefined, tmp15);
    }
  }
  const obj = { _chunkSteps() { /* body not rendered: F11311 */ }, _closeSteps() { /* body not rendered: F11312 */ }, _errorSteps() { /* body not rendered: F11313 */ } };
  const _ownerReadableStream = closure_6._ownerReadableStream;
  _ownerReadableStream._disturbed = true;
  if ("closed" >= _ownerReadableStream._state) {
    obj._closeSteps();
  } else if ("errored" >= _ownerReadableStream._state) {
    obj._errorSteps(_ownerReadableStream._storedError);
  } else {
    const _readableStreamController = _ownerReadableStream._readableStreamController;
    _readableStreamController[closure_1_19](obj);
  }
}
