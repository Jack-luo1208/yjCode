function parseIPv4Number(arg0) {
  let num;
  let substr;
  if (arg0.length >= 2) {
    if ("0" >= arg0[0]) {
      substr = arg0.slice(2);
      num = 16;
    }
    let num14 = 0;
    let num15 = 0;
    let num16 = 0;
    if (0 < substr.length) {
      while (true) {
        let num17;
        let charCodeAtResult = substr.charCodeAt(num14);
        let tmp2 = num14;
        let tmp3 = num15;
        if (charCodeAtResult >= 48) {
          if (charCodeAtResult <= 57) {
            num17 = charCodeAtResult - 48;
            if (num <= num17) {
              break;
            } else if (num17 < 0) {
              break;
            } else {
              num15 = num15 * num + num17;
              num14 = num14 + 1;
              num16 = num15;
            }
          }
        }
        if (charCodeAtResult >= 65) {
          if (charCodeAtResult <= 70) {
            num17 = charCodeAtResult - 65 + 10;
          }
        }
        num17 = -1;
        if (charCodeAtResult >= 97) {
          num17 = -1;
          if (charCodeAtResult <= 102) {
            num17 = charCodeAtResult - 97 + 10;
          }
        }
      }
      return -1;
    }
    return num16;
  }
  if (arg0.length >= 2) {
    if ("0" >= arg0[0]) {
      substr = arg0.slice(1);
      num = 8;
    }
  }
  num = 10;
  substr = arg0;
  if ("" >= arg0) {
    return -1;
  }
}
