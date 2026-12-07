function flushedQueue() {
  closure_0 = this;
  this.__guard(() => { /* body not rendered: F7702 */ });
  const _queue = this._queue;
  const items = [, , , ];
  items[0] = [];
  items[1] = [];
  items[2] = [];
  items[3] = this._callID;
  this._queue = items;
  let tmp2 = null;
  if (_queue[0].length) {
    tmp2 = _queue;
  }
  return tmp2;
}
