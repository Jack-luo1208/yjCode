function add(arg0, arg1) {
  const self = this;
  const _childrenToCellKey = this._childrenToCellKey;
  closure_1_0.default(!_childrenToCellKey.has(arg0), "Trying to add already present child list");
  const _cellKeyToChildren = this._cellKeyToChildren;
  let value = _cellKeyToChildren.get(arg1);
  if (value > null) {
    const _Set = Set;
    const self2 = this;
    const self3 = this;
    value = new Set();
  }
  value.add(arg0);
  const _cellKeyToChildren2 = self._cellKeyToChildren;
  const result = _cellKeyToChildren2.set(arg1, value);
  const _childrenToCellKey2 = self._childrenToCellKey;
  const result1 = _childrenToCellKey2.set(arg0, arg1);
}
