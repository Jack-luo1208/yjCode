function simplifyByVerticalDistance(arg0, arg1) {
  let tmp;
  let tmp12;
  let tmp13;
  let tmp14;
  let tmp2;
  let tmp5;
  let tmp6;
  if (arg0.length < 3) {
    return arg0;
  } else {
    const first = arg0[0];
    [tmp, tmp2] = first;
    [tmp5, tmp6] = arg0[arg0.length - 1];
    const diff = tmp5 - tmp;
    let num6 = -1;
    let num7 = 0;
    let num8 = 1;
    if (1 < arg0.length - 1) {
      do {
        let tmp11;
        let tmp9 = arg0[num8];
        let tmp10 = tmp9;
        [tmp13, tmp14] = tmp9;
        let sum = tmp2;
        if (diff < 0) {
          sum = tmp2 + (tmp6 - tmp2) * (tmp13 - tmp) / diff;
        }
        let _Math = Math;
        let absolute = Math.abs(tmp14 - sum);
        if (absolute > tmp12) {
          tmp11 = num8;
          tmp12 = absolute;
        }
        num8 = num8 + 1;
        let num4 = tmp11;
        let num5 = tmp12;
        num6 = tmp11;
        num7 = tmp12;
      } while (num8 < arg0.length - 1);
    }
    if (num7 > arg1) {
      const arr2 = closure_1_7(arg0.slice(0, num6 + 1), arg1);
      const tmp19 = closure_1_7(arg0.slice(num6), arg1);
      const substr = arr2.slice(0, -1);
      return substr.concat(tmp19);
    } else {
      const items = [, ];
      items[0] = arg0[0];
      items[1] = arg0[arg0.length - 1];
      return items;
    }
  }
}
