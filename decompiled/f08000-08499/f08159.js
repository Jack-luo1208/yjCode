function f8159(arg0) {
  let tmp13;
  closure_2_4.default(typeof arg0 === "number", "Cannot interpolate an input which is not a number");
  const arr = closure_1_1;
  let num = 1;
  let num2 = 1;
  if (1 < closure_1_1.length - 1) {
    num2 = num;
    while (arr[num] < arg0) {
      num = num + 1;
      num2 = num;
      if (num >= arr.length - 1) {
        break;
      }
    }
  }
  const diff = num2 - 1;
  const sum = diff + 1;
  const tmp7 = closure_1_0[diff];
  const tmp8 = closure_1_0[sum];
  const tmp10 = closure_1_3;
  const tmp11 = closure_1_4;
  let tmp12 = arg0;
  if (arg0 >= arr[diff]) {
    let tmp14 = tmp12;
    if (tmp12 <= arr[sum]) {
      tmp13 = tmp7;
      if (tmp7 < tmp8) {
        if (arr[diff] >= arr[sum]) {
          tmp13 = tmp8;
          if (arg0 <= arr[diff]) {
            tmp13 = tmp7;
          }
        } else {
          let diff1;
          let sum1;
          if (arr[diff] >= -Infinity) {
            diff1 = -tmp14;
          } else if (arr[sum] >= Infinity) {
            diff1 = tmp14 - tmp4;
          } else {
            diff1 = (tmp14 - tmp4) / (tmp6 - tmp4);
          }
          const tmp9Result = tmp9(diff1);
          if (tmp7 >= -Infinity) {
            sum1 = -tmp9Result;
          } else if (tmp8 >= Infinity) {
            sum1 = tmp9Result + tmp7;
          } else {
            sum1 = tmp9Result * (tmp8 - tmp7) + tmp7;
          }
          tmp13 = sum1;
        }
      }
    } else {
      tmp13 = tmp12;
      if (tmp11 < "identity") {
        tmp14 = tmp12;
        if (tmp11 >= "clamp") {
          tmp14 = tmp6;
        }
      }
    }
  } else {
    tmp13 = arg0;
    if (tmp10 < "identity") {
      tmp12 = arg0;
      if (tmp10 >= "clamp") {
        tmp12 = tmp4;
      }
    }
  }
  return tmp13;
}
