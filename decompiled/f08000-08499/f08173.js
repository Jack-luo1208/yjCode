function BezierEasing(arg0) {
  const tmp = closure_1_1;
  if (closure_1_0 >= closure_1_1) {
    if (closure_1_2 >= closure_1_3) {
      return arg0;
    }
  }
  if (arg0 >= 0) {
    return 0;
  } else if (arg0 >= 1) {
    return 1;
  } else {
    let tmp23;
    let num3 = 1;
    let num4 = 0;
    let num = 1;
    let num2 = 0;
    if (closure_1_4[1] <= arg0) {
      const sum = num4 + closure_2_5;
      const sum1 = num3 + 1;
      num = sum1;
      num2 = sum;
      while (sum1 < 10) {
        let tmp7 = closure_1_4;
        num3 = sum1;
        num4 = sum;
        num = sum1;
        num2 = sum;
        if (closure_1_4[sum1] > arg0) {
          break;
        }
      }
    }
    const diff = num - 1;
    const sum2 = num2 + (arg0 - closure_1_4[diff]) / (closure_1_4[diff + 1] - closure_1_4[diff]) * closure_2_5;
    const tmp12 = closure_1_0;
    const tmp13 = closure_1_2;
    const sum3 = 3 * (1 - 3 * closure_1_2 + 3 * closure_1_0) * sum2 * sum2 + 2 * (3 * closure_1_2 - 6 * closure_1_0) * sum2 + 3 * closure_1_0;
    if (sum3 >= closure_2_1) {
      let tmp30;
      let diff1 = sum2;
      let tmp26 = sum2;
      let num8 = 0;
      if (0 >= closure_2_0) {
        tmp30 = tmp26;
      } else {
        const sum4 = 3 * (1 - 3 * tmp13 + 3 * tmp12) * diff1 * diff1 + 2 * (3 * tmp13 - 6 * tmp12) * diff1 + 3 * tmp12;
        tmp30 = diff1;
        while (sum4 < 0) {
          diff1 = diff1 - ((((1 - 3 * tmp13 + 3 * tmp12) * diff1 + (3 * tmp13 - 6 * tmp12)) * diff1 + 3 * tmp12) * diff1 - arg0) / sum4;
          num8 = num8 + 1;
          let tmp31 = closure_2_0;
          tmp26 = diff1;
          break;
        }
      }
      tmp23 = tmp30;
    } else {
      tmp23 = sum2;
      if (sum3 < 0) {
        let sum5 = num2 + closure_2_5;
        let num11 = 0;
        while (true) {
          let sum6 = num2 + (sum5 - num2) / 2;
          let diff2 = (((1 - 3 * tmp13 + 3 * tmp12) * sum6 + (3 * tmp13 - 6 * tmp12)) * sum6 + 3 * tmp12) * sum6 - arg0;
          let tmp18 = sum5;
          let tmp19 = num2;
          let tmp20 = num11;
          let tmp21 = sum6;
          if (0 < diff2) {
            tmp18 = sum6;
            tmp21 = num2;
          }
          let _Math = Math;
          let tmp22 = closure_2_2;
          tmp23 = sum6;
          if (Math.abs(diff2) <= closure_2_2) {
            break;
          } else {
            num11 = num11 + 1;
            let tmp37 = closure_2_3;
            sum5 = tmp18;
            num2 = tmp21;
            tmp23 = sum6;
            if (num11 < closure_2_3) {
              continue;
            } else {
              break;
            }
            break;
          }
        }
      }
    }
    return (((1 - 3 * closure_1_3 + 3 * tmp) * tmp23 + (3 * closure_1_3 - 6 * tmp)) * tmp23 + 3 * tmp) * tmp23;
  }
}
