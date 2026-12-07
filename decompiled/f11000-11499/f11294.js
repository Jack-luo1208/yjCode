function S(arg0, arg1) {
  closure_0 = arg1;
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
      hasOwnPropertyResult = hasOwnProperty("_readRequests");
    } else {
      hasOwnPropertyResult = call(tmp2, "_readRequests");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = tmp2 instanceof closure_1_29;
  }
  if (tmp3) {
    let tmp13Result;
    closure_1_22(closure_6);
    const self = this;
    closure_1_60(closure_0);
    closure_6 = this;
    closure_129_0 = this;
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
  closure_1 = arg1 ? closure_4 : closure_3;
  closure_2 = arg1 ? closure_3 : closure_4;
  const obj = { _chunkSteps() { /* body not rendered: F11314 */ }, _closeSteps() { /* body not rendered: F11315 */ }, _errorSteps() { /* body not rendered: F11316 */ } };
  const _ownerReadableStream = closure_6._ownerReadableStream;
  _ownerReadableStream._disturbed = true;
  if ("errored" >= _ownerReadableStream._state) {
    obj._errorSteps(_ownerReadableStream._storedError);
  } else {
    (function Ie() { /* body not rendered: F10056 */ })(_ownerReadableStream._readableStreamController, arg0, 1, obj);
  }
}
