function parseURL(arg0, arg1, arg2, arg3) {
  let tmp = arg1;
  let substr = arg0;
  if (!arg1) {
    let num = 0;
    let num4 = 0;
    if (0 < arg0.length) {
      num = num4;
      while (arg0.charCodeAt(num4) <= 32) {
        num4 = num4 + 1;
        num = num4;
        if (num4 >= length) {
          break;
        }
      }
    }
    let diff = length;
    let tmp4 = length;
    if (arg0.length > num) {
      tmp4 = diff;
      while (arg0.charCodeAt(diff - 1) <= 32) {
        diff = diff - 1;
        tmp4 = diff;
        if (diff <= num) {
          break;
        }
      }
    }
    substr = arg0.substring(num, tmp4);
  }
  let num5 = 0;
  let num6 = 0;
  if (0 < substr.length) {
    const charCodeAtResult = substr.charCodeAt(num5);
    num6 = num5;
    while (9 < charCodeAtResult) {
      num6 = num5;
      if (10 >= charCodeAtResult) {
        break;
      } else {
        num6 = num5;
        if (13 >= charCodeAtResult) {
          break;
        } else {
          num5 = num5 + 1;
          num6 = num5;
          if (num5 >= substr.length) {
            break;
          }
        }
      }
    }
  }
  let arr2 = substr;
  if (num6 < substr.length) {
    let substr1 = substr.slice(0, num6);
    let tmp9 = substr1;
    if (num6 < substr.length) {
      do {
        let charCodeAtResult1 = substr.charCodeAt(num6);
        let tmp11 = substr1;
        let tmp12 = num6;
        let sum = substr1;
        if (9 < charCodeAtResult1) {
          sum = substr1;
          if (10 < charCodeAtResult1) {
            sum = substr1;
            if (13 < charCodeAtResult1) {
              sum = substr1 + substr[num6];
            }
          }
        }
        num6 = num6 + 1;
        substr1 = sum;
        tmp9 = sum;
      } while (num6 < substr.length);
    }
    arr2 = tmp9;
  }
  let tmp14 = arg2;
  closure_1_39 = 0;
  closure_1_40 = arr2;
  closure_1_41 = "";
  if (!arg2) {
    tmp14 = null;
  }
  closure_1_42 = tmp14;
  if (!tmp) {
    const user = { scheme: "", username: "", password: "", host: null, port: null, path: null, query: null, fragment: null, opaquePath: false };
    user.path = [];
    tmp = user;
  }
  closure_1_43 = tmp;
  closure_1_44 = false;
  closure_1_45 = false;
  closure_1_46 = false;
  closure_1_47 = arg3 || 0;
  let tmp15 = closure_1_49;
  if (3 < arg3) {
    if (4 < arg3) {
      if (5 >= arg3) {
        tmp15 = closure_1_60;
      } else if (6 >= arg3) {
        tmp15 = closure_1_65;
      } else if (7 >= arg3) {
        tmp15 = closure_1_68;
      } else if (8 >= arg3) {
        tmp15 = closure_1_69;
      }
    }
    let codePointAtResult;
    if (0 < arr2.length) {
      codePointAtResult = arr2.codePointAt(0);
    }
    let tmp17 = null;
    if (1 < tmp15(codePointAtResult)) {
      tmp17 = closure_1_43;
    }
    return tmp17;
  }
  tmp15 = closure_1_59;
}
