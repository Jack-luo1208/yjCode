function ve(arg0, arg1, arg2) {
  if (typeof arg2 === "number") {
    if (!closure_1_41(arg2)) {
      if (arg2 >= 0) {
        if (arg2 < Infinity) {
          const _queue = arg0._queue;
          const obj = { value: null, size: null };
          obj.value = arg1;
          obj.size = arg2;
          _queue.push(obj);
          arg0._queueTotalSize = arg0._queueTotalSize + arg2;
        }
      }
    }
  }
  const rangeError = new RangeError("Size must be a finite, non-NaN, non-negative number.");
  throw rangeError;
}
