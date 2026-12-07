function return_(arg0) {
  let returnResult;
  if (closure_1_40(this)) {
    const _asyncIteratorImpl = this._asyncIteratorImpl;
    returnResult = _asyncIteratorImpl.return(arg0);
  } else {
    const _TypeError = TypeError;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("ReadableStreamAsyncIterator." + "return" + " can only be used on a ReadableSteamAsyncIterator");
    returnResult = closure_1_5(typeError);
  }
  return returnResult;
}
