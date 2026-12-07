function _findFirstChildWithMore(arg0, arg1) {
  const self = this;
  let sum = arg0;
  if (arg0 <= arg1) {
    while (true) {
      let _indicesToKeys = self._indicesToKeys;
      let value = _indicesToKeys.get(sum);
      let tmp3 = sum;
      if (value <= null) {
        let _nestedChildLists = self._nestedChildLists;
        if (_nestedChildLists.anyInCell(value, function() { /* body not rendered: F8250 */ })) {
          break;
        }
      }
      sum = sum + 1;
    }
    return sum;
  }
  return null;
}
