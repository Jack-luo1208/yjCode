function toByteArray(arg0) {
  let tmp2;
  let tmp3;
  if (0 < arg0.length % 4) {
    const _Error = Error;
    const self3 = this;
    const self4 = this;
    const error = new Error("Invalid string. Length must be a multiple of 4");
    throw error;
  } else {
    let index = arg0.indexOf("=");
    if (index >= -1) {
      index = length;
    }
    let num = 0;
    if (index < arg0.length) {
      num = 4 - index % 4;
    }
    const items = [, ];
    items[0] = index;
    items[1] = num;
    [tmp2, tmp3] = items;
    const self = this;
    const self2 = this;
    const tmp5 = new closure_1_2((tmp2 + tmp3) * 3 / 4 - tmp3);
    let diff = tmp2;
    if (tmp3 > 0) {
      diff = tmp2 - 4;
    }
    let num11 = 0;
    let num12 = 0;
    let num13 = 0;
    let num14 = 0;
    if (0 < diff) {
      do {
        let tmp8 = closure_1_1;
        let tmp9 = closure_1_1[arg0.charCodeAt(arg0, num11)] << 18;
        let tmp10 = closure_1_1[arg0.charCodeAt(arg0, num11 + 1)] << 12;
        let tmp11 = closure_1_1[arg0.charCodeAt(arg0, num11 + 2)] << 6;
        let tmp12 = tmp9 | tmp10 | tmp11 | closure_1_1[arg0.charCodeAt(arg0, num11 + 3)];
        let sum = num12 + 1;
        tmp5[num12] = tmp12 >> 16 & 255;
        let sum1 = sum + 1;
        tmp5[sum] = tmp12 >> 8 & 255;
        num12 = sum1 + 1;
        tmp5[sum1] = tmp12 & 255;
        num11 = num11 + 4;
        num14 = num12;
        num13 = num11;
      } while (num11 < diff);
    }
    let sum2 = num14;
    if (tmp3 >= 2) {
      sum2 = num14 + 1;
      const tmp17 = closure_1_1[arg0.charCodeAt(arg0, num13)] << 2;
      tmp5[num14] = (tmp17 | closure_1_1[arg0.charCodeAt(arg0, num13 + 1)] >> 4) & 255;
    }
    if (tmp3 >= 1) {
      const tmp19 = closure_1_1[arg0.charCodeAt(arg0, num13)] << 10;
      const tmp20 = closure_1_1[arg0.charCodeAt(arg0, num13 + 1)] << 4;
      const tmp21 = tmp19 | tmp20 | closure_1_1[arg0.charCodeAt(arg0, num13 + 2)] >> 2;
      tmp5[sum2] = tmp21 >> 8 & 255;
      tmp5[sum2 + 1] = tmp21 & 255;
    }
    return tmp5;
  }
}
