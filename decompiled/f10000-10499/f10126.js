function value(arg0) {
  const self = this;
  if (this._queueTotalSize > 0) {
    closure_1_56(self, arg0);
  } else {
    const _autoAllocateChunkSize = self._autoAllocateChunkSize;
    if (undefined < _autoAllocateChunkSize) {
      const _ArrayBuffer = ArrayBuffer;
      const self2 = this;
      const self3 = this;
      const arrayBuffer = new ArrayBuffer(_autoAllocateChunkSize);
      const obj = { buffer: null, bufferByteLength: null, byteOffset: 0, byteLength: null, bytesFilled: 0, minimumFill: 1, elementSize: 1, viewConstructor: null, readerType: "default" };
      obj.buffer = arrayBuffer;
      obj.bufferByteLength = _autoAllocateChunkSize;
      obj.byteLength = _autoAllocateChunkSize;
      const _Uint8Array = Uint8Array;
      obj.viewConstructor = Uint8Array;
      const _pendingPullIntos = self._pendingPullIntos;
      _pendingPullIntos.push(obj);
    }
    closure_1_26(tmp, arg0);
    closure_1_46(self);
  }
}
