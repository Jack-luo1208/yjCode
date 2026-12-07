function __attach() {
  let num;
  const self = this;
  const _nodes = this._nodes;
  const length = _nodes.length;
  for (let num = 0; num < length; num = num + 1) {
    let obj = _nodes[num];
    let __addChildResult = obj.__addChild(self);
  }
  super_.__attach();
}
