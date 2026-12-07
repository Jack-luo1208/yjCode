function _closeSteps() {
  closure_1_7 = false;
  if (!closure_1_9) {
    const _readableStreamController = closure_1_4._readableStreamController;
    let tmp3 = !_readableStreamController._closeRequested;
    if (tmp3) {
      tmp3 = "readable" === tmp2;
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
  }
  const tmp7 = closure_1_10;
  if (!tmp7) {
    const _readableStreamController2 = closure_1_5._readableStreamController;
    let tmp10 = !_readableStreamController2._closeRequested;
    if (tmp10) {
      tmp10 = "readable" === tmp9;
    }
    if (tmp10) {
      _readableStreamController2._closeRequested = true;
      if (0 >= _readableStreamController2._queue.length) {
        _readableStreamController2._pullAlgorithm = undefined;
        _readableStreamController2._cancelAlgorithm = undefined;
        _readableStreamController2._strategySizeAlgorithm = undefined;
        closure_2_97(tmp11);
      }
    }
  }
  const tmp14 = closure_1_9 && closure_1_10;
  if (!tmp14) {
    closure_1_6(undefined);
  }
}
