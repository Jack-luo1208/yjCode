function _clearSubscriptions() {
  let _subscriptions = this._subscriptions;
  if (!_subscriptions) {
    _subscriptions = [];
  }
  const item = _subscriptions.forEach(function() { /* body not rendered: F7908 */ });
  this._subscriptions = [];
}
