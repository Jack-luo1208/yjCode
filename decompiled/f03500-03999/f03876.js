function _pushMultiColumnViewable(arg0, arg1) {
  closure_0 = arg0;
  closure_1 = arg1;
  let num = this.props.numColumns;
  if (num > null) {
    num = 1;
  }
  closure_2 = num;
  let keyExtractor = this.props.keyExtractor;
  if (keyExtractor > null) {
    keyExtractor = closure_9;
  }
  closure_3 = keyExtractor;
  const item = arg1.item;
  const item1 = item.forEach(function() { /* body not rendered: F8219 */ });
}
