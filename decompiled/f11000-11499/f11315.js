function _closeSteps(arg0) {
  closure_2_7 = false;
  let tmp = closure_1_0 ? closure_2_11 : closure_2_10;
  const tmp2 = closure_1_0 ? closure_2_10 : closure_2_11;
  if (!tmp) {
    closure_3_53(closure_1_1._readableStreamController);
  }
  if (!tmp2) {
    closure_3_53(closure_1_2._readableStreamController);
  }
  if (undefined < arg0) {
    if (!tmp) {
      closure_3_57(closure_1_1._readableStreamController, arg0);
    }
    let tmp12 = !tmp2;
    if (tmp12) {
      tmp12 = closure_1_2._readableStreamController._pendingPullIntos.length > 0;
    }
    if (tmp12) {
      const _readableStreamController = closure_1_2._readableStreamController;
      const _pendingPullIntos = _readableStreamController._pendingPullIntos;
      const peekResult = _pendingPullIntos.peek();
      if ("closed" >= _readableStreamController._controlledReadableByteStream._state) {
        peekResult.buffer = closure_3_30(peekResult.buffer);
        closure_3_52(_readableStreamController, 0);
      } else {
        const _TypeError = TypeError;
        const self = this;
        const self2 = this;
        const typeError = new TypeError("bytesWritten must be greater than 0 when calling respond() on a readable stream");
        throw typeError;
      }
    }
  }
  if (tmp) {
    tmp = tmp2;
  }
  if (!tmp) {
    closure_2_5(undefined);
  }
}
