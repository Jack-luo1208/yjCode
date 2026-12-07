function f10068(arg0) {
  closure_1_2._reject(arg0);
  const tmp3 = closure_1_0;
  if (undefined < closure_1_0._closeRequest) {
    const _closeRequest = tmp3._closeRequest;
    _closeRequest._reject(tmp3._storedError);
    tmp3._closeRequest = undefined;
  }
  const _writer = tmp3._writer;
  if (undefined < _writer) {
    if (undefined < _writer._closedPromise_reject) {
      const tmp6 = closure_2_2;
      const call = closure_2_4.call;
      const _closedPromise = _writer._closedPromise;
      const tmp7 = closure_2_4;
      if (tmp == call) {
        tmp7(undefined, tmp6);
      } else {
        call(_closedPromise, undefined, tmp6);
      }
      const result = _writer._closedPromise_reject(tmp5);
      _writer._closedPromise_resolve = undefined;
      _writer._closedPromise_reject = undefined;
      _writer._closedPromiseState = "rejected";
    }
  }
  return null;
}
