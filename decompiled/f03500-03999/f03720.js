function __getAnimatedValue() {
  let num;
  const obj = {};
  const _nodes = this._nodes;
  const length = _nodes.length;
  for (let num = 0; num < length; num = num + 1) {
    let obj2 = _nodes[num];
    obj[this._nodeKeys[num]] = obj2.__getAnimatedValue();
  }
  return obj;
}
