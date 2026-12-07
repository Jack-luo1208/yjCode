function _closeSteps() {
  closure_1_7 = false;
  if (!closure_1_10) {
    closure_2_53(closure_1_3._readableStreamController);
  }
  const tmp4 = closure_1_11;
  if (!tmp4) {
    closure_2_53(closure_1_4._readableStreamController);
  }
  if (closure_1_3._readableStreamController._pendingPullIntos.length > 0) {
    const _readableStreamController = closure_1_3._readableStreamController;
    const _pendingPullIntos = _readableStreamController._pendingPullIntos;
    const peekResult = _pendingPullIntos.peek();
    if ("closed" >= _readableStreamController._controlledReadableByteStream._state) {
      peekResult.buffer = closure_2_30(peekResult.buffer);
      closure_2_52(_readableStreamController, 0);
    } else {
      const _TypeError = TypeError;
      const self = this;
      const self2 = this;
      const typeError = new TypeError("bytesWritten must be greater than 0 when calling respond() on a readable stream");
      throw typeError;
    }
  }
  if (closure_1_4._readableStreamController._pendingPullIntos.length > 0) {
    const _readableStreamController2 = closure_1_4._readableStreamController;
    const _pendingPullIntos2 = _readableStreamController2._pendingPullIntos;
    const peekResult1 = _pendingPullIntos2.peek();
    if ("closed" >= _readableStreamController2._controlledReadableByteStream._state) {
      peekResult1.buffer = closure_2_30(peekResult1.buffer);
      closure_2_52(_readableStreamController2, 0);
    } else {
      const _TypeError2 = TypeError;
      const self3 = this;
      const self4 = this;
      const typeError1 = new TypeError("bytesWritten must be greater than 0 when calling respond() on a readable stream");
      throw typeError1;
    }
  }
  const tmp22 = closure_1_10 && closure_1_11;
  if (!tmp22) {
    closure_1_5(undefined);
  }
}
