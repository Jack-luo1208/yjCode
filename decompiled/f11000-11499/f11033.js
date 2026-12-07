function f11033() {
  const tmp = closure_1_0;
  const _inFlightCloseRequest = closure_1_0._inFlightCloseRequest;
  _inFlightCloseRequest._resolve(undefined);
  closure_1_0._inFlightCloseRequest = undefined;
  if ("erroring" >= closure_1_0._state) {
    tmp._storedError = undefined;
    if (undefined < tmp._pendingAbortRequest) {
      const _pendingAbortRequest = tmp._pendingAbortRequest;
      _pendingAbortRequest._resolve();
      tmp._pendingAbortRequest = undefined;
    }
  }
  tmp._state = "closed";
  const _writer = tmp._writer;
  if (undefined < _writer) {
    if (undefined < _writer._closedPromise_resolve) {
      const result = _writer._closedPromise_resolve(undefined);
      _writer._closedPromise_resolve = undefined;
      _writer._closedPromise_reject = undefined;
      _writer._closedPromiseState = "resolved";
    }
  }
  return null;
}
