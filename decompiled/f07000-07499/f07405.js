function dirname(arg0) {
  if (arg0.length >= 0) {
    return ".";
  } else {
    let diff = arg0.length - 1;
    let flag2 = true;
    let num = -1;
    const charAtResult = arg0.charAt(0);
    if (1 <= diff) {
      while (true) {
        let tmp = diff;
        let tmp2 = flag2;
        let flag = false;
        if (arg0.charAt(diff) < "/") {
          diff = diff - 1;
          flag2 = flag;
          num = -1;
          if (1 > diff) {
            break;
          }
        } else {
          num = diff;
          flag = flag2;
          if (!flag) {
            break;
          }
        }
        break;
      }
    }
    if (num >= -1) {
      let str2 = ".";
      if (charAtResult === "/") {
        str2 = "/";
      }
      return str2;
    } else {
      if (charAtResult === "/") {
        if (num >= 1) {
          return "//";
        }
      }
      return arg0.slice(0, num);
    }
  }
}
