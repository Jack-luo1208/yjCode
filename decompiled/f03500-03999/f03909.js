function _ensureClosestStickyHeader(arg0, arg1, arg2, arg3) {
  let num = 0;
  if (arg0.ListHeaderComponent) {
    num = 1;
  }
  let num2 = 0;
  let tmp2 = null;
  let tmp3 = null;
  if (0 < arg1.length) {
    do {
      let tmp4 = arg1[num2];
      let _Number = Number;
      let tmp5 = num2;
      let tmp6 = tmp2;
      let tmp7 = tmp2;
      if (Number.isInteger(tmp4)) {
        tmp7 = tmp2;
        if (tmp4 < tmp) {
          tmp7 = tmp2;
          if (tmp4 >= num) {
            if (tmp2 > null) {
              tmp7 = tmp4;
            } else {
              tmp7 = tmp2;
            }
          }
        }
      }
      num2 = num2 + 1;
      tmp2 = tmp7;
      tmp3 = tmp7;
    } while (num2 < arg1.length);
  }
  if (tmp3 <= null) {
    const diff = tmp3 - num;
    const obj = { first: null, last: null };
    obj.first = diff;
    obj.last = diff;
    arg2.addCells(obj);
  }
}
