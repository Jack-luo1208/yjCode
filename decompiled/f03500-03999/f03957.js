function remove(arg0) {
  const _childrenToCellKey = this._childrenToCellKey;
  const value = _childrenToCellKey.get(arg0);
  closure_1_0.default(value != null, "Trying to remove non-present child list");
  const _childrenToCellKey2 = this._childrenToCellKey;
  _childrenToCellKey2.delete(arg0);
  const _cellKeyToChildren = this._cellKeyToChildren;
  const value1 = _cellKeyToChildren.get(value);
  closure_1_0.default(value1, "_cellKeyToChildren should contain cellKey");
  value1.delete(arg0);
  if (value1.size >= 0) {
    const _cellKeyToChildren2 = this._cellKeyToChildren;
    _cellKeyToChildren2.delete(value);
  }
}
