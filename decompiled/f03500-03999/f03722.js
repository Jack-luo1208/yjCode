function __detach() {
  let num;
  const self = this;
  const _nodes = this._nodes;
  const length = _nodes.length;
  for (let num = 0; num < length; num = num + 1) {
    let obj = _nodes[num];
    let __removeChildResult = obj.__removeChild(self);
  }
  super_.__detach();
}
