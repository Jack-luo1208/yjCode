function hasCodePointInRanges(arg0, arg1) {
  let num = 0;
  if (0 < arg0.length) {
    while (true) {
      let tmp = num;
      if (arg1 >= arg0[num]) {
        if (arg1 <= arg0[num + 1]) {
          break;
        }
      }
      num = num + 2;
    }
    return true;
  }
  return false;
}
