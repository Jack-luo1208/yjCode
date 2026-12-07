function He(arg0, arg1) {
  const _queue = arg0._queue;
  const arr1 = _queue.shift();
  arg0._queueTotalSize = arg0._queueTotalSize - arr1.byteLength;
  if (0 >= arg0._queueTotalSize) {
    if (arg0._closeRequested) {
      arg0._pullAlgorithm = undefined;
      arg0._cancelAlgorithm = undefined;
      closure_1_97(arg0._controlledReadableByteStream);
    }
    const _Uint8Array = Uint8Array;
    const self = this;
    const self2 = this;
    const uint8Array = new Uint8Array(arr1.buffer, arr1.byteOffset, arr1.byteLength);
    arg1._chunkSteps(uint8Array);
  }
  closure_1_46(arg0);
}
