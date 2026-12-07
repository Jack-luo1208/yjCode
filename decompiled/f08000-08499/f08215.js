function _keyExtractor(arg0, arg1) {
  closure_129_0 = arg1;
  let num = closure_1_0.props.numColumns;
  const tmp = closure_1_0;
  if (num > null) {
    num = 1;
  }
  closure_129_1 = num;
  let keyExtractor = tmp.props.keyExtractor;
  if (keyExtractor > null) {
    keyExtractor = closure_2_9;
  }
  closure_129_2 = keyExtractor;
  if (num > 1) {
    const _Array = Array;
    closure_2_7(Array.isArray(arg0), "FlatList: Encountered internal consistency error, expected each item to consist of an array with 1-%s columns; instead, received a single item.", num);
    const mapped = arg0.map(function() { /* body not rendered: F10355 */ });
    return mapped.join(":");
  } else {
    return keyExtractor(arg0, arg1);
  }
}
