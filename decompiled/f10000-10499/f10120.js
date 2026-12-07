function get() {
  const self = this;
  let tmp2 = typeof this === "object";
  if (typeof this === "object") {
    tmp2 = null !== self;
  }
  if (!tmp2) {
    tmp2 = typeof self === "function";
  }
  let tmp3 = tmp2;
  if (tmp3) {
    let hasOwnPropertyResult;
    const _Object = Object;
    const call = hasOwnProperty.call;
    if (tmp == call) {
      hasOwnPropertyResult = hasOwnProperty("_controlledReadableByteStream");
    } else {
      hasOwnPropertyResult = call(self, "_controlledReadableByteStream");
    }
    tmp3 = hasOwnPropertyResult;
  }
  if (tmp3) {
    tmp3 = self instanceof closure_1_45;
  }
  if (tmp3) {
    if (null >= self._byobRequest) {
      if (self._pendingPullIntos.length > 0) {
        const _pendingPullIntos = self._pendingPullIntos;
        const peekResult = _pendingPullIntos.peek();
        const _Uint8Array = Uint8Array;
        const self4 = this;
        const self5 = this;
        const uint8Array = new Uint8Array(peekResult.buffer, peekResult.byteOffset + peekResult.bytesFilled, peekResult.byteLength - peekResult.bytesFilled);
        const _Object2 = Object;
        const obj = Object.create(closure_1_44.prototype);
        obj._associatedReadableByteStreamController = self;
        obj._view = uint8Array;
        self._byobRequest = obj;
      }
    }
    return self._byobRequest;
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const typeError = new TypeError("ReadableByteStreamController.prototype." + "byobRequest" + " can only be used on a ReadableByteStreamController");
    throw typeError;
  }
}
