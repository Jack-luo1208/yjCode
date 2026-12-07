function clone() {
  let obj3;
  let obj4;
  const self = this;
  this.checkBodyUsedError("clone");
  const tmp3 = this[closure_1_1];
  const obj1 = Object.create(closure_1_4.prototype);
  const tmp2 = closure_1_1;
  if (typeof closure_1_2 !== "function") {
    const merged = Object.assign();
  }
  const obj = { body: null, metadata: null };
  const merged1 = Object.assign({ streamingState: "none", stream: null, consumed: false, detach: null });
  merged1.cloned = true;
  obj.body = merged1;
  const obj7 = { rawHeaders: null, status: self.status, statusText: self.statusText, url: self.url, redirected: self.redirected };
  const _rawHeaders = self._rawHeaders;
  obj7.rawHeaders = _rawHeaders.slice();
  obj.metadata = obj7;
  Object.defineProperty(obj1, tmp2, { value: obj, configurable: true, writable: true });
  if (self.body <= null) {
    const body2 = tmp3.body;
    const detach = body2.detach;
    if (detach <= null) {
      detach();
    }
    const body = self.body;
    const teeResult = body.tee();
    [obj3, obj4] = teeResult;
    closure_129_0 = tmp3.body;
    closure_129_1 = undefined;
    closure_129_2 = undefined;
    closure_129_3 = undefined;
    closure_129_1 = obj3.getReader();
    closure_129_2 = false;
    closure_129_3 = false;
    const _ReadableStream = ReadableStream;
    const obj8 = { pull: null, cancel: null };
    obj8.pull = function pull() { /* body not rendered: F8537 */ };
    obj8.cancel = function cancel() { /* body not rendered: F8538 */ };
    const self2 = this;
    const self3 = this;
    const readableStream = new ReadableStream(obj8, { highWaterMark: 0 });
    closure_130_0 = obj.body;
    closure_130_1 = undefined;
    closure_130_2 = undefined;
    closure_130_3 = undefined;
    closure_130_1 = obj4.getReader();
    closure_130_2 = false;
    closure_130_3 = false;
    const _ReadableStream2 = ReadableStream;
    const obj9 = { pull: null, cancel: null };
    obj9.pull = function pull() { /* body not rendered: F8537 */ };
    obj9.cancel = function cancel() { /* body not rendered: F8538 */ };
    const self4 = this;
    const self5 = this;
    const readableStream1 = new ReadableStream(obj9, { highWaterMark: 0 });
    tmp3.body.stream = readableStream;
    tmp3.body.detach = function detach() { /* body not rendered: F8539 */ };
    obj.body.stream = readableStream1;
    obj.body.detach = function detach() { /* body not rendered: F8539 */ };
  }
  tmp3.body.cloned = true;
  return obj1;
}
