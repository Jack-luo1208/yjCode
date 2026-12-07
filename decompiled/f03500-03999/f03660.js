function addListener(arg0) {
  let _listeners;
  let x;
  closure_129_1 = this;
  closure_129_0 = arg0;
  const tmp = +closure_1_2;
  closure_1_2 = tmp + 1;
  const StringResult = String(tmp);
  function jointCallback() { /* body not rendered: F8178 */ }
  const point = { x: x.addListener(jointCallback), y: null };
  ({ x, _listeners } = this);
  const y = this.y;
  point.y = y.addListener(jointCallback);
  _listeners[StringResult] = point;
  return StringResult;
}
