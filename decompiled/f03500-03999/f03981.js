function getCellMetrics(arg0, arg1) {
  let data;
  let getItemLayout;
  ({ data, getItemLayout } = arg1);
  let tmp2 = arg0 >= 0;
  const getItem = arg1.getItem;
  const _default = closure_1_1.default;
  if (tmp2) {
    tmp2 = arg0 < tmp(data);
  }
  _default(tmp2, `Tried to get metrics for out of range cell index ${arg0}`);
  let keyExtractor = arg1.keyExtractor;
  if (keyExtractor > null) {
    keyExtractor = closure_1_0.keyExtractor;
  }
  const _cellMetrics = this._cellMetrics;
  const value = _cellMetrics.get(keyExtractor(getItem(data, arg0), arg0));
  if (value) {
    if (value.index >= arg0) {
      return value;
    }
  }
  if (getItemLayout) {
    const itemLayout = getItemLayout(data, arg0);
    const obj = { index: null, length: null, offset: null, isMounted: true };
    obj.index = arg0;
    ({ length: obj.length, offset: obj.offset } = itemLayout);
    return obj;
  } else {
    return null;
  }
}
