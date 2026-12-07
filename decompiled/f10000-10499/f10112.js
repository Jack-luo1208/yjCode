function _return(arg0) {
  let _returnStepsResult;
  const self = this;
  closure_129_1 = this;
  closure_129_0 = arg0;
  if (this._ongoingPromise) {
    const fn = function t() { /* body not rendered: F11055 */ };
    const call = closure_1_4.call;
    const _ongoingPromise = self._ongoingPromise;
    _returnStepsResult = tmp == call ? closure_1_4(fn, fn) : call(_ongoingPromise, fn, fn);
    const tmp3 = closure_1_4;
  } else {
    _returnStepsResult = self._returnSteps(arg0);
  }
  self._ongoingPromise = _returnStepsResult;
  return self._ongoingPromise;
}
