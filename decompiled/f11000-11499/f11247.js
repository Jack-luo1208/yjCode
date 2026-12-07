function l(arg0) {
  let tmp3Result;
  closure_129_0 = closure_1_0;
  closure_129_1 = arg0;
  const _transformStreamController = closure_1_0._transformStreamController;
  closure_129_2 = _transformStreamController;
  if (closure_1_0._backpressure) {
    let tmp5Result;
    const fn2 = function() { /* body not rendered: F11320 */ };
    const call2 = closure_2_4.call;
    const _backpressureChangePromise = closure_1_0._backpressureChangePromise;
    const tmp5 = closure_2_4;
    if (tmp == call2) {
      tmp5Result = tmp5(fn2, undefined);
    } else {
      tmp5Result = call2(_backpressureChangePromise, fn2, undefined);
    }
    tmp3Result = tmp5Result;
  } else {
    closure_130_0 = _transformStreamController;
    const fn = function() { /* body not rendered: F10092 */ };
    const call = closure_2_4.call;
    const _transformAlgorithmResult = _transformStreamController._transformAlgorithm(arg0);
    const tmp3 = closure_2_4;
    if (tmp == call) {
      tmp3Result = tmp3(undefined, fn);
    } else {
      tmp3Result = call(_transformAlgorithmResult, undefined, fn);
    }
  }
  return tmp3Result;
}
