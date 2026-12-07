function __invokeCallback(arg0, arg1) {
  let value;
  const self = this;
  this._lastFlush = Date.now();
  this._eventLoopStartTime = this._lastFlush;
  if (arg0 & 1) {
    const _successCallbacks = self._successCallbacks;
    value = _successCallbacks.get(tmp);
  } else {
    const _failureCallbacks = self._failureCallbacks;
    value = _failureCallbacks.get(tmp);
  }
  if (value) {
    const _successCallbacks2 = self._successCallbacks;
    _successCallbacks2.delete(arg0 >>> 1);
    const _failureCallbacks2 = self._failureCallbacks;
    _failureCallbacks2.delete(arg0 >>> 1);
    const items = [];
    HermesBuiltin.applyArguments(arg1, 0);
    HermesBuiltin.applyWithNewTarget(items, undefined);
  }
}
