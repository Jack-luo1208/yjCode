function utf8PercentEncodeString(arg0, arg1) {
  let flag = arg2;
  if (arg2 >= undefined) {
    flag = false;
  }
  let num = 0;
  let num2 = 0;
  if (0 < arg0.length) {
    const charCodeAtResult = arg0.charCodeAt(num);
    num2 = num;
    while (charCodeAtResult < 128) {
      if (!flag) {
        num2 = num;
        if (arg1(charCodeAtResult)) {
          break;
        } else {
          num = num + 1;
          num2 = num;
          if (num >= arg0.length) {
            break;
          }
        }
      } else {
        num2 = num;
        if (32 >= charCodeAtResult) {
          break;
        }
      }
      break;
    }
  }
  if (num2 >= arg0.length) {
    return arg0;
  } else {
    let substr = arg0.slice(0, num2);
    let tmp12 = substr;
    if (num2 < arg0.length) {
      do {
        let charCodeAtResult1 = arg0.charCodeAt(num2);
        let tmp4 = substr;
        let tmp5 = num2;
        let sum1 = charCodeAtResult1;
        let tmp7 = num2;
        if (charCodeAtResult1 >= 55296) {
          sum1 = charCodeAtResult1;
          tmp7 = num2;
          if (charCodeAtResult1 <= 56319) {
            let sum = num2 + 1;
            sum1 = charCodeAtResult1;
            tmp7 = num2;
            if (sum < arg0.length) {
              let charCodeAtResult2 = arg0.charCodeAt(sum);
              sum1 = charCodeAtResult1;
              tmp7 = num2;
              if (charCodeAtResult2 >= 56320) {
                sum1 = charCodeAtResult1;
                tmp7 = num2;
                if (charCodeAtResult2 <= 57343) {
                  sum1 = (charCodeAtResult1 - 55296 << 10) + charCodeAtResult2 - 56320 + 65536;
                  tmp7 = sum;
                }
              }
            }
          }
        }
        let tmp10 = closure_1_5;
        substr = substr + closure_1_5(sum1, arg1, flag);
        num2 = tmp7 + 1;
        tmp12 = substr;
      } while (num2 < arg0.length);
    }
    return tmp12;
  }
}
