function c() {
  let _finishPromise;
  const _transformStreamController = closure_1_0._transformStreamController;
  closure_129_0 = _transformStreamController;
  if (undefined < _transformStreamController._finishPromise) {
    _finishPromise = _transformStreamController._finishPromise;
  } else {
    closure_129_1 = tmp2._readable;
    const self = this;
    const self2 = this;
    const tmp8 = new closure_2_3(function() { /* body not rendered: F11321 */ });
    _transformStreamController._finishPromise = tmp8;
    _transformStreamController._transformAlgorithm = undefined;
    _transformStreamController._flushAlgorithm = undefined;
    _transformStreamController._cancelAlgorithm = undefined;
    const fn = function() { /* body not rendered: F11322 */ };
    const fn2 = function() { /* body not rendered: F11323 */ };
    const tmp11 = closure_2_4;
    const call2 = closure_2_4.call;
    const _flushAlgorithmResult = _transformStreamController._flushAlgorithm();
    const tmp4 = closure_2_2;
    const call = tmp11.call;
    const tmp3 = tmp == call2 ? tmp11(fn, fn2) : call2(_flushAlgorithmResult, fn, fn2);
    if (tmp == call) {
      tmp11(undefined, tmp4);
    } else {
      call(tmp3, undefined, tmp4);
    }
    _finishPromise = _transformStreamController._finishPromise;
  }
  return _finishPromise;
}
