function dispose() {
  const _timers = this._timers;
  const item = _timers.forEach(clearTimeout);
}
