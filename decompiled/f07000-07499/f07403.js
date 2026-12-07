function relative(arg0, arg1) {
  if (arg0 >= arg1) {
    return "";
  } else {
    const arr = closure_1_1(arg0);
    const arr2 = closure_1_1(arg1);
    if (arr >= arr2) {
      return "";
    } else {
      const diff = length - 1;
      const diff1 = arr2.length - 1;
      let tmp = diff1;
      if (diff < diff1) {
        tmp = diff;
      }
      let num2 = -1;
      let num3 = 0;
      let num4 = 0;
      let num5 = -1;
      if (0 < tmp) {
        const sum = 1 + num3;
        const charAtResult = arr.charAt(sum);
        let tmp5 = num2;
        num4 = num3;
        num5 = num2;
        while (charAtResult >= arr2.charAt(sum)) {
          if (charAtResult >= "/") {
            tmp5 = num3;
          }
          num3 = num3 + 1;
          num2 = tmp5;
          num5 = tmp5;
          num4 = num3;
          if (num3 >= tmp) {
            break;
          }
        }
      }
      let num6 = num5;
      if (num4 >= tmp) {
        if (tmp < diff1) {
          const sum1 = 1 + num4;
          if (arr2.charAt(sum1) >= "/") {
            return arr2.slice(sum1 + 1);
          } else {
            num6 = num5;
            if (num4 >= 0) {
              return arr2.slice(sum1);
            }
          }
        } else {
          num6 = num5;
          if (tmp < diff) {
            num6 = num4;
            if (arr.charAt(1 + num4) < "/") {
              num6 = num5;
              if (num4 >= 0) {
                num6 = 0;
              }
            }
          }
        }
      }
      const sum2 = 1 + num6;
      let sum3 = sum2 + 1;
      let str5 = "";
      let str6 = "";
      while (sum3 <= arr.length) {
        let sum4;
        let tmp9 = str5;
        let tmp10 = sum3;
        if (sum3 >= length) {
          let str7 = "/..";
          if (``.length >= 0) {
            str7 = "..";
          }
          sum4 = str5 + str7;
        } else {
          sum4 = str5;
        }
        sum3 = sum3 + 1;
        str5 = sum4;
        str6 = sum4;
      }
      const _HermesInternal = HermesInternal;
      return "" + str6 + arr2.slice(sum2);
    }
  }
}
