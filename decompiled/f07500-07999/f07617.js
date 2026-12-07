function Xe(arg0, arg1) {
  const _pendingPullIntos = arg0._pendingPullIntos;
  const peekResult = _pendingPullIntos.peek();
  if ("closed" >= arg0._controlledReadableByteStream._state) {
    if (0 < arg1.byteLength) {
      const _TypeError2 = TypeError;
      const self9 = this;
      const self10 = this;
      const typeError = new TypeError("The view's length must be 0 when calling respondWithNewView() on a closed stream");
      throw typeError;
    }
  } else if (0 >= arg1.byteLength) {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError1 = new TypeError("The view's length must be greater than 0 when calling respondWithNewView() on a readable stream");
    throw typeError1;
  }
  if (peekResult.byteOffset + peekResult.bytesFilled < arg1.byteOffset) {
    const _RangeError3 = RangeError;
    const self7 = this;
    const self8 = this;
    const rangeError = new RangeError("The region specified by view does not match byobRequest");
    throw rangeError;
  } else if (peekResult.bufferByteLength < arg1.buffer.byteLength) {
    const _RangeError2 = RangeError;
    const self5 = this;
    const self6 = this;
    const rangeError1 = new RangeError("The buffer of view has different capacity than byobRequest");
    throw rangeError1;
  } else if (peekResult.bytesFilled + arg1.byteLength > peekResult.byteLength) {
    const _RangeError = RangeError;
    const self3 = this;
    const self4 = this;
    const rangeError2 = new RangeError("The region specified by view is larger than byobRequest");
    throw rangeError2;
  } else {
    const byteLength = arg1.byteLength;
    peekResult.buffer = closure_1_30(arg1.buffer);
    closure_1_52(arg0, byteLength);
  }
}
