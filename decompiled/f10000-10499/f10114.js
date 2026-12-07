function _returnSteps(arg0) {
  const self = this;
  closure_129_0 = arg0;
  if (this._isFinished) {
    const obj1 = { value: null, done: true };
    obj1.value = arg0;
    return Promise.resolve(obj1);
  } else {
    self._isFinished = true;
    const _reader = self._reader;
    if (self._preventCancel) {
      closure_1_22(_reader);
      const obj = { value: null, done: true };
      obj.value = arg0;
      closure_130_0 = obj;
      const self2 = this;
      const self3 = this;
      const tmp10 = new closure_1_3(function() { /* body not rendered: F10048 */ });
      return tmp10;
    } else {
      let tmp5Result;
      const tmp2 = closure_1_96(_reader._ownerReadableStream, arg0);
      closure_1_22(_reader);
      const fn = () => { /* body not rendered: F11060 */ };
      const call = closure_1_4.call;
      const tmp5 = closure_1_4;
      if (tmp == call) {
        tmp5Result = tmp5(fn, undefined);
      } else {
        tmp5Result = call(tmp2, fn, undefined);
      }
      return tmp5Result;
    }
  }
}
