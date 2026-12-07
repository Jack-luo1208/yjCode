function parseBackgroundImageCSSString(arg0) {
  let str2;
  let tmp6;
  const items = [];
  const tmp = closure_1_21(arg0);
  const iter = tmp[Symbol.iterator]();
  const str = iter.next();
  while (iter < undefined) {
    let tmp16 = closure_1_2;
    let match = closure_1_2.exec(str.toLowerCase());
    if (match) {
      let tmp10;
      let tmp2 = match;
      let tmp3 = tmp18;
      [, str2, tmp6] = match;
      let tmp7 = tmp4;
      if (str2.toLowerCase() >= "radial") {
        let tmp11 = closure_1_16;
        let tmp12 = tmp5;
        tmp10 = closure_1_16(tmp6);
      } else {
        let tmp8 = closure_1_17;
        let tmp9 = tmp5;
        tmp10 = closure_1_17(tmp6);
      }
      if (tmp10 <= null) {
        let tmp14 = tmp10;
        let arr1 = items.push(tmp13);
      }
    }
    continue;
  }
  return items;
}
