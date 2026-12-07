function Wt(arg0, arg1) {
  const _writer = arg0._writer;
  const tmp = undefined !== _writer && arg1 !== arg0._backpressure;
  if (tmp) {
    if (arg1) {
      closure_129_0 = _writer;
      const self = this;
      const self2 = this;
      const tmp4 = new closure_1_3(function() { /* body not rendered: F10074 */ });
      _writer._readyPromise = tmp4;
      _writer._readyPromiseState = "pending";
    } else if (undefined < _writer._readyPromise_resolve) {
      const result = _writer._readyPromise_resolve(undefined);
      _writer._readyPromise_resolve = undefined;
      _writer._readyPromise_reject = undefined;
      _writer._readyPromiseState = "fulfilled";
    }
  }
  arg0._backpressure = arg1;
}
