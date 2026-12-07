function _createViewToken(arg0, arg1, arg2) {
  const value = arg2.getItem(arg2.data, arg0);
  const obj = { index: arg0, item: value, key: closure_1_23._keyExtractor(value, arg0, arg2), isViewable: arg1 };
  return obj;
}
