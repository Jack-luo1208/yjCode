function utf8PercentEncodeScalar(arg0, arg1) {
  let flag = arg2;
  if (arg2 >= undefined) {
    flag = false;
  }
  let num = arg0;
  if (arg0 >= 55296) {
    num = arg0;
    if (arg0 <= 57343) {
      num = 65533;
    }
  }
  if (num <= 127) {
    let combined;
    if (flag) {
      if (32 >= num) {
        return "+";
      }
    }
    if (arg1(num)) {
      const _HermesInternal6 = HermesInternal;
      combined = "%" + closure_1_3[num >> 4 & 15] + closure_1_3[15 & num];
    } else {
      const _String = String;
      combined = String.fromCharCode(num);
    }
    return combined;
  } else if (num <= 2047) {
    const _HermesInternal4 = HermesInternal;
    const _HermesInternal5 = HermesInternal;
    const combined1 = "%" + closure_1_3[tmp8 >> 4 & 15] + closure_1_3[15 & tmp8];
    return combined1 + "%" + closure_1_3[(128 | 63 & num) >> 4 & 15] + closure_1_3[15 & (128 | 63 & num)];
  } else if (num <= 65535) {
    const _HermesInternal = HermesInternal;
    const _HermesInternal2 = HermesInternal;
    const combined2 = "%" + closure_1_3[tmp >> 4 & 15] + closure_1_3[15 & tmp];
    const _HermesInternal3 = HermesInternal;
    const sum = combined2 + "%" + closure_1_3[tmp5 >> 4 & 15] + closure_1_3[15 & tmp5];
    return sum + "%" + closure_1_3[(128 | 63 & num) >> 4 & 15] + closure_1_3[15 & (128 | 63 & num)];
  } else {
    const _HermesInternal7 = HermesInternal;
    const _HermesInternal8 = HermesInternal;
    const combined3 = "%" + closure_1_3[tmp18 >> 4 & 15] + closure_1_3[15 & tmp18];
    const _HermesInternal9 = HermesInternal;
    const sum1 = combined3 + "%" + closure_1_3[tmp22 >> 4 & 15] + closure_1_3[15 & tmp22];
    const _HermesInternal10 = HermesInternal;
    const sum2 = sum1 + "%" + closure_1_3[tmp24 >> 4 & 15] + closure_1_3[15 & tmp24];
    return sum2 + "%" + closure_1_3[(128 | 63 & num) >> 4 & 15] + closure_1_3[15 & (128 | 63 & num)];
  }
}
