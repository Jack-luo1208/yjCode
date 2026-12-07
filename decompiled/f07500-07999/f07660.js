function next() {
  let nextResult;
  if (closure_1_40(this)) {
    const iter = this._asyncIteratorImpl;
    nextResult = iter.next();
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("ReadableStreamAsyncIterator." + "next" + " can only be used on a ReadableSteamAsyncIterator");
    nextResult = closure_1_5(typeError);
  }
  return nextResult;
}
