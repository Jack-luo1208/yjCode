function __makeNative(arg0) {
  let num;
  const _nodes = this._nodes;
  const length = _nodes.length;
  for (let num = 0; num < length; num = num + 1) {
    let obj = _nodes[num];
    let __makeNativeResult = obj.__makeNative(arg0);
  }
  super_.__makeNative(arg0);
}
