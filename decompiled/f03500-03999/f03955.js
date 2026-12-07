function ChildListCollection() {
  const merged = Object.assign({ _cellKeyToChildren: null, _childrenToCellKey: null });
  merged[0] = new Map();
  const map = new Map();
  merged[1] = new Map();
  const map1 = new Map();
  return merged;
}
