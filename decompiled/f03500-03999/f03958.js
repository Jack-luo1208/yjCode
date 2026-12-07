function forEach(arg0) {
  const _cellKeyToChildren = this._cellKeyToChildren;
  const values = _cellKeyToChildren.values();
  const iter = values[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp3 = nextResult;
    let iter2 = nextResult[Symbol.iterator]();
    let tmp4 = nextResult;
    let tmp5 = iter2;
    while (iter2 < undefined) {
      let tmp6 = arg0(iter2.next());
      continue;
    }
    continue;
  }
}
