function Oe(arg0, arg1, arg2, arg3) {
  const _queue = arg0._queue;
  const obj = { buffer: arg1, byteOffset: 0, byteLength: arg3 };
  _queue.push(obj);
  arg0._queueTotalSize = arg0._queueTotalSize + arg3;
}
