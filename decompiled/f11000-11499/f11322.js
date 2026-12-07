function f11322() {
  const tmp2 = closure_1_1;
  if ("errored" >= closure_1_1._state) {
    const obj2 = closure_1_0;
    if (undefined < closure_1_0._finishPromise_reject) {
      const tmp9 = closure_2_2;
      const call = closure_2_4.call;
      const _finishPromise = obj2._finishPromise;
      const tmp10 = closure_2_4;
      if (tmp == call) {
        tmp10(undefined, tmp9);
      } else {
        call(_finishPromise, undefined, tmp9);
      }
      const result = obj2._finishPromise_reject(tmp8);
      obj2._finishPromise_resolve = undefined;
      obj2._finishPromise_reject = undefined;
    }
  } else {
    const _readableStreamController = tmp2._readableStreamController;
    let tmp3 = !_readableStreamController._closeRequested;
    if (tmp3) {
      tmp3 = "readable" === tmp14;
    }
    if (tmp3) {
      _readableStreamController._closeRequested = true;
      if (0 >= _readableStreamController._queue.length) {
        _readableStreamController._pullAlgorithm = undefined;
        _readableStreamController._cancelAlgorithm = undefined;
        _readableStreamController._strategySizeAlgorithm = undefined;
        closure_2_97(tmp4);
      }
    }
    const obj = closure_1_0;
    if (undefined < closure_1_0._finishPromise_resolve) {
      const result1 = obj._finishPromise_resolve();
      obj._finishPromise_resolve = undefined;
      obj._finishPromise_reject = undefined;
    }
  }
  return null;
}
