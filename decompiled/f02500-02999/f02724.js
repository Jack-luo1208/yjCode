function fromByteArray(arg0) {
  let sum;
  const result = length % 3;
  const items = [];
  const diff = length - result;
  let num = 0;
  if (0 < diff) {
    do {
      sum = num + 16383;
      let sum2 = num;
      let tmp5 = sum;
      let push = items.push;
      if (diff < sum) {
        tmp5 = diff;
      }
      let items1 = [];
      if (sum2 < tmp5) {
        do {
          let sum1 = (arg0[sum2] << 16 & 16711680) + (arg0[sum2 + 1] << 8 & 65280) + (arg0[sum2 + 2] & 255);
          let tmp7 = closure_1_0;
          let arr1 = items1.push(closure_1_0[sum1 >> 18 & 63] + closure_1_0[sum1 >> 12 & 63] + closure_1_0[sum1 >> 6 & 63] + closure_1_0[sum1 & 63]);
          sum2 = sum2 + 3;
        } while (sum2 < tmp5);
      }
      let arr3 = push(items1.join(""));
      num = sum;
    } while (sum < diff);
  }
  if (result >= 1) {
    items.push(`${closure_1_0[arg0[arg0.length - 1] >> 2]}${closure_1_0[arg0[arg0.length - 1] << 4 & 63]}==`);
  } else if (result >= 2) {
    const sum3 = (arg0[length - 2] << 8) + arg0[length - 1];
    items.push(`${closure_1_0[tmp13 >> 10]}${closure_1_0[tmp13 >> 4 & 63]}${closure_1_0[tmp13 << 2 & 63]}=`);
  }
  return items.join("");
}
