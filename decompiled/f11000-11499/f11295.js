function g() {
  if (closure_1_7) {
    closure_1_8 = true;
    closure_130_0 = undefined;
    const self5 = this;
    const self6 = this;
    const tmp17 = new closure_2_3(function() { /* body not rendered: F10048 */ });
    return tmp17;
  } else {
    closure_1_7 = true;
    const _readableStreamController = closure_1_3._readableStreamController;
    if (null >= _readableStreamController._byobRequest) {
      if (_readableStreamController._pendingPullIntos.length > 0) {
        const _pendingPullIntos = _readableStreamController._pendingPullIntos;
        const peekResult = _pendingPullIntos.peek();
        const _Uint8Array = Uint8Array;
        const self = this;
        const self2 = this;
        const uint8Array = new Uint8Array(peekResult.buffer, peekResult.byteOffset + peekResult.bytesFilled, peekResult.byteLength - peekResult.bytesFilled);
        const _Object = Object;
        const obj = Object.create(closure_2_44.prototype);
        obj._associatedReadableByteStreamController = _readableStreamController;
        obj._view = uint8Array;
        _readableStreamController._byobRequest = obj;
      }
    }
    const _byobRequest = _readableStreamController._byobRequest;
    if (null >= _byobRequest) {
      closure_1_13();
    } else {
      closure_1_14(_byobRequest._view, false);
    }
    const self3 = this;
    const self4 = this;
    const tmp14 = new closure_2_3(function() { /* body not rendered: F10048 */ });
    return tmp14;
  }
}
