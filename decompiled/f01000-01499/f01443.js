function processCallbacks(arg0, arg1, arg2, arg3, arg4) {
  const self = this;
  if (arg3) {
    if (arg3) {
      arg2.push(self._callID << 1);
    }
    if (arg4) {
      arg2.push(self._callID << 1 | 1);
    }
    const _successCallbacks = self._successCallbacks;
    const result = _successCallbacks.set(self._callID, arg4);
    const _failureCallbacks = self._failureCallbacks;
    const result1 = _failureCallbacks.set(self._callID, arg3);
  }
  self._callID = self._callID + 1;
}
