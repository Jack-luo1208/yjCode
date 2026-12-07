function next() {
  let _nextStepsResult;
  const self = this;
  closure_129_0 = this;
  if (this._ongoingPromise) {
    const fn = function e() { /* body not rendered: F11054 */ };
    const call = closure_1_4.call;
    const _ongoingPromise = self._ongoingPromise;
    _nextStepsResult = tmp == call ? closure_1_4(fn, fn) : call(_ongoingPromise, fn, fn);
    const tmp3 = closure_1_4;
  } else {
    _nextStepsResult = self._nextSteps();
  }
  self._ongoingPromise = _nextStepsResult;
  return self._ongoingPromise;
}
