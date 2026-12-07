function __callFunction(arg0, arg1, arg2) {
  let combined;
  closure_3 = this;
  closure_1 = arg0;
  closure_2 = arg1;
  closure_0 = arg2;
  this._lastFlush = Date.now();
  this._eventLoopStartTime = this._lastFlush;
  const trace = closure_1.trace;
  if (this.__spy) {
    const _HermesInternal2 = HermesInternal;
    combined = "" + arg0 + "." + arg1 + "(" + closure_2(arg2) + ")";
  } else {
    const _HermesInternal = HermesInternal;
    combined = "" + arg0 + "." + arg1 + "(...)";
  }
  trace(combined, function() { /* body not rendered: F7706 */ });
}
