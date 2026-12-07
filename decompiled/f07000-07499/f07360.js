function pause() {
  const self = this;
  closure_0 = this;
  const _state = this._state;
  const items = ["active"];
  if (items.includes(_state)) {
    const _nativeTask = self._nativeTask;
    const resolved = Promise.resolve(_nativeTask.pause());
    self._pauseRequest = resolved.then(function() { /* body not rendered: F9835 */ });
  } else {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self2 = this;
    const self3 = this;
    const error = new Error("Cannot call " + "pause" + "() in state \"" + _state + "\"");
    throw error;
  }
}
