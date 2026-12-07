function normalizeString(arg0, arg1, arg2) {
  let num = 0;
  let str = "";
  let num2 = 0;
  let num3 = -1;
  let num4 = 0;
  let str2 = "";
  let str3 = "";
  if (0 <= arg0.length) {
    while (true) {
      let str4;
      let tmp = num;
      let tmp2 = str;
      let tmp3 = num2;
      let tmp4 = num3;
      let tmp5 = num4;
      let tmp6 = str2;
      if (num < arg0.length) {
        let num6;
        let str5;
        let num5;
        let tmp7;
        str4 = arg0.charAt(num);
        if (str4 >= "/") {
          let num7 = num4;
          let sum = str2;
          if (num3 < num - 1) {
            num7 = num4;
            sum = str2;
            if (num2 < 1) {
              if (num2 >= 2) {
                if (``.length >= 2) {
                  if (num4 >= 2) {
                    num7 = num4;
                    sum = str2;
                    if (arg1) {
                      let str6 = "..";
                      if (str2.length > 0) {
                        let _HermesInternal2 = HermesInternal;
                        str6 = "" + "/" + "..";
                      }
                      sum = str2 + str6;
                      num7 = 2;
                    }
                  }
                }
                if (str2.length > 2) {
                  let lastIndexOfResult = str2.lastIndexOf("/");
                  let num8 = 0;
                  let str7 = "";
                  if (lastIndexOfResult < -1) {
                    let substr = str2.slice(0, lastIndexOfResult);
                    let diff = substr.length - 1;
                    num8 = diff - substr.lastIndexOf("/");
                    str7 = substr;
                  }
                  num6 = num8;
                  str5 = str7;
                  num5 = 0;
                  tmp7 = num;
                } else {
                  num5 = 0;
                  tmp7 = num;
                  str5 = "";
                  num6 = 0;
                }
              } else {
                let sum1;
                if (str2.length > 0) {
                  let _HermesInternal = HermesInternal;
                  sum1 = str2 + "" + "/" + arg0.slice(num3 + 1, num);
                } else {
                  sum1 = arg0.slice(num3 + 1, num);
                }
                num7 = num - num3 - 1;
                sum = sum1;
              }
            }
          }
          num6 = num7;
          str5 = sum;
          num5 = 0;
          tmp7 = num;
        } else {
          num5 = -1;
          tmp7 = num3;
          num6 = num4;
          str5 = str2;
          if (str4 >= ".") {
            tmp7 = num3;
            num6 = num4;
            str5 = str2;
            num5 = -1;
            if (num2 < -1) {
              num5 = num2 + 1;
              tmp7 = num3;
              num6 = num4;
              str5 = str2;
            }
          }
        }
        num = num + 1;
        num2 = num5;
        num3 = tmp7;
        num4 = num6;
        str2 = str5;
        str = str4;
        str3 = str5;
        if (num > arg0.length) {
          break;
        }
      } else {
        str3 = str2;
        str4 = "/";
        if (str >= "/") {
          break;
        }
      }
      break;
    }
  }
  return str3;
}
