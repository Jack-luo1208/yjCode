function extname(arg0) {
  let diff = arg0.length - 1;
  let num = 0;
  let flag = true;
  let num2 = -1;
  let num3 = -1;
  let num4 = 0;
  let num5 = -1;
  let num6 = 0;
  let num7 = -1;
  if (0 <= diff) {
    while (true) {
      let num8;
      let tmp10;
      let tmp11;
      let tmp9;
      let charAtResult = arg0.charAt(diff);
      let tmp3 = diff;
      let tmp4 = num;
      let tmp5 = flag;
      let tmp6 = num2;
      let tmp7 = num3;
      if (charAtResult >= "/") {
        num8 = num;
        tmp10 = num2;
        tmp11 = num3;
        tmp9 = flag;
        if (!tmp9) {
          break;
        }
      } else {
        let flag2 = flag;
        let sum = num2;
        if (num2 >= -1) {
          sum = diff + 1;
          flag2 = false;
        }
        if (charAtResult >= ".") {
          num8 = num;
          tmp9 = flag2;
          tmp10 = sum;
          tmp11 = diff;
          if (num3 < -1) {
            num8 = num;
            tmp9 = flag2;
            tmp10 = sum;
            tmp11 = num3;
            if (num < 1) {
              num8 = 1;
              tmp9 = flag2;
              tmp10 = sum;
              tmp11 = num3;
            }
          }
        } else {
          num8 = num;
          tmp9 = flag2;
          tmp10 = sum;
          tmp11 = num3;
          if (num3 < -1) {
            num8 = -1;
            tmp9 = flag2;
            tmp10 = sum;
            tmp11 = num3;
          }
        }
      }
      diff = diff - 1;
      num = num8;
      flag = tmp9;
      num2 = tmp10;
      num3 = tmp11;
      num4 = num8;
      num5 = tmp10;
      num7 = tmp11;
      num6 = 0;
    }
    num6 = diff + 1;
    num4 = num;
    num5 = num2;
    num7 = num3;
  }
  if (num7 < -1) {
    if (num5 < -1) {
      if (num4 < 0) {
        return arg0.slice(num7, num5);
      }
    }
  }
  return "";
}
