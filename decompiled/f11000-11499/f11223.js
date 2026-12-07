function f11223(arg0) {
  let tmp = typeof arg0 === "object";
  if (typeof arg0 === "object") {
    tmp = null !== arg0;
  }
  if (!tmp) {
    tmp = typeof arg0 === "function";
  }
  if (tmp) {
    if (arg0.done) {
      const _readableStreamController = closure_1_0._readableStreamController;
      let tmp10 = !_readableStreamController._closeRequested;
      if (tmp10) {
        tmp10 = "readable" === tmp9;
      }
      if (tmp10) {
        _readableStreamController._closeRequested = true;
        if (0 >= _readableStreamController._queue.length) {
          _readableStreamController._pullAlgorithm = undefined;
          _readableStreamController._cancelAlgorithm = undefined;
          _readableStreamController._strategySizeAlgorithm = undefined;
          closure_2_97(tmp11);
        }
      }
    } else {
      closure_2_88(closure_1_0._readableStreamController, arg0.value);
    }
  } else {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("The promise returned by the iterator.next() method must fulfill with an object");
    throw typeError;
  }
}
