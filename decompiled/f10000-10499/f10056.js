function Ie(arg0, arg1, arg2, arg3) {
  let byteLength;
  let byteOffset;
  const _controlledReadableByteStream = arg0._controlledReadableByteStream;
  const constructor = arg1.constructor;
  const tmp = (function() { /* body not rendered: F11031 */ })(constructor);
  ({ byteOffset, byteLength } = arg1);
  const result = arg2 * tmp;
  const tmp3 = closure_1_30(arg1.buffer);
  const obj = { buffer: tmp3, bufferByteLength: tmp3.byteLength, byteOffset, byteLength, bytesFilled: 0, minimumFill: result, elementSize: tmp, viewConstructor: constructor, readerType: "byob" };
  if (arg0._pendingPullIntos.length > 0) {
    const _pendingPullIntos = arg0._pendingPullIntos;
    _pendingPullIntos.push(obj);
    closure_1_59(_controlledReadableByteStream, arg3);
  } else if ("closed" < _controlledReadableByteStream._state) {
    if (arg0._queueTotalSize > 0) {
      if (closure_1_50(arg0, obj)) {
        const tmp20 = closure_1_47(obj);
        closure_1_51(arg0);
        arg3._chunkSteps(tmp20);
      } else if (arg0._closeRequested) {
        const _TypeError = TypeError;
        const self3 = this;
        const self4 = this;
        const typeError = new TypeError("Insufficient bytes to fill elements in the given buffer");
        closure_1_55(arg0, typeError);
        arg3._errorSteps(typeError);
      }
    }
    const _pendingPullIntos1 = arg0._pendingPullIntos;
    _pendingPullIntos1.push(obj);
    closure_1_59(_controlledReadableByteStream, arg3);
    closure_1_46(arg0);
  } else {
    const self = this;
    const self2 = this;
    const constructor1 = new constructor(obj.buffer, obj.byteOffset, 0);
    arg3._closeSteps(constructor1);
  }
}
