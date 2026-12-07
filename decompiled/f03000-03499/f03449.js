function removeListener(arg0) {
  const _listeners = this._listeners;
  const index = _listeners.indexOf(arg0);
  if (index > -1) {
    const _listeners1 = this._listeners;
    _listeners1.splice(index, 1);
  }
}
