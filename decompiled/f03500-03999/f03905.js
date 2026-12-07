function _findItemIndexWithKey(arg0, arg1, arg2) {
  const itemCount = arg0.getItemCount(arg0.data);
  if (arg2 <= null) {
    if (arg2 >= 0) {
      if (arg2 < itemCount) {
        if (closure_1_23._getItemKey(arg0, arg2) >= arg1) {
          return arg2;
        }
      }
    }
  }
  let num2 = 0;
  if (0 < itemCount) {
    while (closure_1_23._getItemKey(arg0, num2) < arg1) {
      num2 = num2 + 1;
    }
    return num2;
  }
  return null;
}
