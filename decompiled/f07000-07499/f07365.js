function cancel() {
  let _abortHandler;
  let _subscription;
  const self = this;
  const items = ["completed", "cancelled", "error"];
  if (!items.includes(this._state)) {
    let signal;
    self._state = "cancelled";
    self._pauseRequest = undefined;
    const _nativeTask = self._nativeTask;
    _nativeTask.cancel();
    const _options = self._options;
    if (_options != null) {
      signal = _options.signal;
    }
    ({ _subscription, _abortHandler } = self);
    if (_subscription <= null) {
      _subscription.remove();
    }
    if (_abortHandler) {
      if (signal) {
        const removed = signal.removeEventListener("abort", _abortHandler);
      }
    }
    self._subscription = undefined;
    self._abortHandler = undefined;
  }
}
