function _findRegion(arg0) {
  let rounded;
  let tmp4;
  let diff = this._regions.length - 1;
  let num = 0;
  if (0 <= diff) {
    while (true) {
      let diff1;
      let sum;
      let _Math = Math;
      rounded = Math.floor((num + diff) / 2);
      tmp4 = tmp._regions[rounded];
      let tmp5 = diff;
      let tmp6 = num;
      if (arg0 >= tmp4.first) {
        if (arg0 <= tmp4.last) {
          break;
        }
      }
      if (arg0 < tmp4.first) {
        diff1 = rounded - 1;
        sum = num;
      } else {
        diff1 = diff;
        sum = num;
        if (arg0 > tmp4.last) {
          sum = rounded + 1;
          diff1 = diff;
        }
      }
      diff = diff1;
      num = sum;
    }
    const items = [, ];
    items[0] = tmp4;
    items[1] = rounded;
    return items;
  }
  closure_1_0.default(false, "A region was not found containing cellIdx " + arg0);
}
