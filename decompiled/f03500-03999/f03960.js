function anyInCell(arg0, arg1) {
  const _cellKeyToChildren = this._cellKeyToChildren;
  let value = _cellKeyToChildren.get(arg0);
  if (value > null) {
    value = [];
  }
  const iter = value[Symbol.iterator]();
  while (iter < undefined) {
    if (arg1(iter.next())) {
      let tmp = iter;
      iter.return();
      let flag = true;
      return true;
    }
  }
  return false;
}
