function f11034(arg0) {
  let _writableStreamController;
  let _writer;
  const tmp = closure_1_0;
  const _inFlightCloseRequest = closure_1_0._inFlightCloseRequest;
  _inFlightCloseRequest._reject(arg0);
  closure_1_0._inFlightCloseRequest = undefined;
  if (undefined < closure_1_0._pendingAbortRequest) {
    const _pendingAbortRequest = tmp._pendingAbortRequest;
    _pendingAbortRequest._reject(arg0);
    tmp._pendingAbortRequest = undefined;
  }
  if ("writable" < tmp._state) {
    closure_2_70(tmp);
  } else {
    tmp._state = "erroring";
    tmp._storedError = arg0;
    ({ _writer, _writableStreamController } = tmp);
    if (undefined < _writer) {
      closure_2_74(_writer, arg0);
    }
    const tmp7 = !(undefined !== tmp._inFlightWriteRequest || undefined !== tmp._inFlightCloseRequest) && _writableStreamController._started;
    if (tmp7) {
      closure_2_70(tmp);
    }
  }
  return null;
}
