function elementsThatOverlapOffsets(arg0, arg1, arg2) {
  let num2;
  let num = arg3;
  if (arg3 >= undefined) {
    num = 1;
  }
  const items = [];
  for (let num2 = 0; num2 < arg0.length; num2 = num2 + 1) {
    let tmp2 = arg0[num2];
    let diff = tmp - 1;
    let tmp4 = num2;
    let num3 = 0;
    if (0 <= diff) {
      let sum;
      while (true) {
        let _Math = Math;
        sum = num3 + Math.floor((diff - num3) / 2);
        let cellMetricsApprox = arg2.getCellMetricsApprox(sum, arg1);
        let result = cellMetricsApprox.offset * num;
        let diff1 = diff;
        let tmp8 = num3;
        if (sum < 0) {
          if (sum >= 0) {
            if (tmp2 <= (cellMetricsApprox.offset + cellMetricsApprox.length) * num) {
              break;
            } else {
              let sum1 = sum + 1;
              diff = diff1;
              num3 = sum1;
            }
          }
        }
        diff1 = sum - 1;
        sum1 = num3;
      }
      items[num2] = sum;
    }
  }
  return items;
}
