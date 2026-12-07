function forEachInCell(arg0, arg1) {
  const _cellKeyToChildren = this._cellKeyToChildren;
  let value = _cellKeyToChildren.get(arg0);
  if (value > null) {
    value = [];
  }
  const iter = value[Symbol.iterator]();
  while (iter < undefined) {
    let tmp = arg1(iter.next());
    continue;
  }
}
