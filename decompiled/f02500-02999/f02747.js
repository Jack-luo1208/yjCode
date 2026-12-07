function _registerEvents() {
  const self = this;
  closure_0 = this;
  const _eventEmitter = this._eventEmitter;
  const items = [, , , ];
  items[0] = _eventEmitter.addListener("websocketMessage", function() { /* body not rendered: F7954 */ });
  const _eventEmitter2 = self._eventEmitter;
  items[1] = _eventEmitter2.addListener("websocketOpen", function() { /* body not rendered: F7955 */ });
  const _eventEmitter3 = self._eventEmitter;
  items[2] = _eventEmitter3.addListener("websocketClosed", () => { /* body not rendered: F7956 */ });
  const _eventEmitter4 = self._eventEmitter;
  items[3] = _eventEmitter4.addListener("websocketFailed", function() { /* body not rendered: F7957 */ });
  self._subscriptions = items;
}
