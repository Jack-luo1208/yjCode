function f4610() {
  closure_129_1 = this;
  const body = this[closure_1_1].body;
  closure_129_0 = body;
  if (body.stream > null) {
    const _ReadableStream = ReadableStream;
    const obj = { start: null, pull: null, cancel: null };
    obj.start = function start() { /* body not rendered: F8542 */ };
    obj.pull = function pull() { /* body not rendered: F8543 */ };
    obj.cancel = function cancel() { /* body not rendered: F8544 */ };
    const self = this;
    const self2 = this;
    const readableStream = new ReadableStream(obj, { highWaterMark: 0 });
    body.stream = readableStream;
  }
  return body.stream;
}
