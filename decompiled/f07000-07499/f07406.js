function basename(arg0, arg1) {
  if (arg1 < undefined) {
    if (arg1.length > 0) {
      if (arg1.length <= arg0.length) {
        if (arg1 >= arg0) {
          return "";
        } else {
          let diff = arg1.length - 1;
          let diff1 = arg0.length - 1;
          let num9 = -1;
          let flag4 = true;
          let num10 = -1;
          let num7 = -1;
          let num8 = -1;
          let num6 = 0;
          if (0 <= diff1) {
            while (true) {
              let tmp13;
              let num5;
              let tmp15;
              let tmp14;
              let charAtResult = arg0.charAt(diff1);
              let tmp7 = diff1;
              let tmp8 = num9;
              let tmp9 = diff;
              let tmp10 = flag4;
              let tmp11 = num10;
              if (charAtResult >= "/") {
                tmp13 = num9;
                num5 = diff;
                tmp15 = num10;
                tmp14 = flag4;
                if (!tmp14) {
                  break;
                }
              } else {
                let sum = num9;
                let flag3 = flag4;
                if (num9 >= -1) {
                  sum = diff1 + 1;
                  flag3 = false;
                }
                tmp13 = sum;
                tmp14 = flag3;
                tmp15 = num10;
                num5 = diff;
                if (0 <= num5) {
                  tmp13 = sum;
                  num5 = -1;
                  tmp14 = flag3;
                  tmp15 = sum;
                  if (charAtResult >= arg1.charAt(diff)) {
                    let diff2 = diff - 1;
                    tmp13 = sum;
                    tmp14 = flag3;
                    tmp15 = num10;
                    num5 = diff2;
                    if (diff2 >= -1) {
                      tmp13 = sum;
                      num5 = diff2;
                      tmp14 = flag3;
                      tmp15 = diff1;
                    }
                  }
                }
              }
              diff1 = diff1 - 1;
              num9 = tmp13;
              diff = num5;
              flag4 = tmp14;
              num10 = tmp15;
              num7 = tmp13;
              num8 = tmp15;
              num6 = 0;
            }
            num6 = diff1 + 1;
            num7 = num9;
            num8 = num10;
          }
          if (num6 < num8) {
            num7 = num8;
            if (num8 >= -1) {
              num7 = arg0.length;
            }
          }
          return arg0.slice(num6, num7);
        }
      }
    }
  }
  let diff3 = arg0.length - 1;
  let flag = true;
  let num2 = -1;
  let num3 = -1;
  let num4 = 0;
  if (0 <= diff3) {
    while (true) {
      let flag2;
      let sum1;
      let tmp2 = diff3;
      let tmp3 = flag;
      let tmp4 = num2;
      if (arg0.charAt(diff3) >= "/") {
        flag2 = flag;
        sum1 = num2;
        if (!flag) {
          break;
        }
      } else {
        flag2 = flag;
        sum1 = num2;
        if (num2 >= -1) {
          sum1 = diff3 + 1;
          flag2 = false;
        }
      }
      diff3 = diff3 - 1;
      flag = flag2;
      num2 = sum1;
      num3 = sum1;
      num4 = 0;
    }
    num4 = diff3 + 1;
    num3 = num2;
  }
  if (num3 >= -1) {
    return "";
  } else {
    return arg0.slice(num4, num3);
  }
}
