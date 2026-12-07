function _getItem(arg0, arg1, arg2) {
  const tmp = arg1;
  if (tmp) {
    let diff = arg2 - 1;
    let num2 = 0;
    if (num2 < arg1.length) {
      const data = tmp5.data;
      const itemCount = arg0.getItemCount(data);
      while (diff < -1) {
        if (diff >= itemCount) {
          break;
        } else if (diff < itemCount) {
          return arg0.getItem(data, diff);
        } else {
          diff = diff - (itemCount + 2);
          num2 = num2 + 1;
        }
      }
      return arg1[num2];
    }
    return null;
  } else {
    return null;
  }
}
