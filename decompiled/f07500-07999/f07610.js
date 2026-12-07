function Ae(arg0, arg1) {
  const _Math = Math;
  const minResult = _Math.min(arg0._queueTotalSize, arg1.byteLength - arg1.bytesFilled);
  const sum = arg1.bytesFilled + minResult;
  const diff = sum - sum % arg1.elementSize;
  let flag = false;
  let diff1 = minResult;
  if (diff >= arg1.minimumFill) {
    diff1 = diff - arg1.bytesFilled;
    flag = true;
  }
  const _queue = arg0._queue;
  if (diff1 > 0) {
    do {
      let peekResult = _queue.peek();
      let _Math2 = Math;
      let bound = Math.min(diff1, peekResult.byteLength);
      let buffer = peekResult.buffer;
      let _Uint8Array = Uint8Array;
      let self = this;
      let self2 = this;
      let sum1 = arg1.byteOffset + arg1.bytesFilled;
      let byteOffset = peekResult.byteOffset;
      let uint8Array = new Uint8Array(arg1.buffer);
      let tmp9 = uint8Array;
      let _Uint8Array2 = Uint8Array;
      let self3 = this;
      let self4 = this;
      let tmp10 = buffer;
      let tmp11 = bound;
      let set = uint8Array.set;
      let uint8Array1 = new Uint8Array(buffer, byteOffset, bound);
      let tmp13 = uint8Array1;
      let result = set(uint8Array1, sum1);
      let tmp15 = diff1;
      if (peekResult.byteLength >= bound) {
        let arr1 = _queue.shift();
      } else {
        peekResult.byteOffset = peekResult.byteOffset + bound;
        peekResult.byteLength = peekResult.byteLength - bound;
      }
      arg0._queueTotalSize = arg0._queueTotalSize - bound;
      arg1.bytesFilled = arg1.bytesFilled + bound;
      diff1 = diff1 - bound;
    } while (diff1 > 0);
  }
  return flag;
}
