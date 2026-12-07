function componentWillUnmount() {
  const _subscriptions = this._subscriptions;
  const item = _subscriptions.forEach(() => { /* body not rendered: F8404 */ });
}
