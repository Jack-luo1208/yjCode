function s(arg0) {
  let _finishPromise;
  closure_129_0 = arg0;
  const _transformStreamController = closure_1_0._transformStreamController;
  closure_129_1 = _transformStreamController;
  if (undefined < _transformStreamController._finishPromise) {
    _finishPromise = _transformStreamController._finishPromise;
  } else {
    closure_129_2 = tmp2._readable;
    const self = this;
    const self2 = this;
    const tmp8 = new closure_2_3(function() { /* body not rendered: F11324 */ });
    _transformStreamController._finishPromise = tmp8;
    _transformStreamController._transformAlgorithm = undefined;
    _transformStreamController._flushAlgorithm = undefined;
    _transformStreamController._cancelAlgorithm = undefined;
    const fn = function() { /* body not rendered: F11325 */ };
    const fn2 = function() { /* body not rendered: F11326 */ };
    const tmp11 = closure_2_4;
    const call2 = closure_2_4.call;
    const _cancelAlgorithmResult = _transformStreamController._cancelAlgorithm(arg0);
    const tmp4 = closure_2_2;
    const call = tmp11.call;
    const tmp3 = tmp == call2 ? tmp11(fn, fn2) : call2(_cancelAlgorithmResult, fn, fn2);
    if (tmp == call) {
      tmp11(undefined, tmp4);
    } else {
      call(tmp3, undefined, tmp4);
    }
    _finishPromise = _transformStreamController._finishPromise;
  }
  return _finishPromise;
}
