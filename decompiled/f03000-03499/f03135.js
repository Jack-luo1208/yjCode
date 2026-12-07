function startsWithWindowsDriveLetter(arg0, arg1) {
  const diff = arg0.length - arg1;
  if (diff < 2) {
    return false;
  } else {
    let codePointAtResult1;
    let codePointAtResult;
    if (arg1 < arg0.length) {
      codePointAtResult = arg0.codePointAt(arg1);
    }
    const sum = arg1 + 1;
    if (sum < arg0.length) {
      codePointAtResult1 = arg0.codePointAt(sum);
    }
    let tmp5 = codePointAtResult >= 65;
    if (tmp5) {
      tmp5 = codePointAtResult <= 90;
    }
    if (!tmp5) {
      let tmp6 = codePointAtResult >= 97;
      if (tmp6) {
        tmp6 = codePointAtResult <= 122;
      }
      tmp5 = tmp6;
    }
    if (tmp5) {
      let tmp7 = 58 === codePointAtResult1;
      if (!tmp7) {
        tmp7 = 124 === codePointAtResult1;
      }
      tmp5 = tmp7;
    }
    if (tmp5) {
      if (2 >= diff) {
        return true;
      } else {
        const sum1 = arg1 + 2;
        let codePointAtResult2;
        if (sum1 < arg0.length) {
          codePointAtResult2 = arg0.codePointAt(sum1);
        }
        let tmp10 = 47 === codePointAtResult2;
        if (!tmp10) {
          tmp10 = 92 === codePointAtResult2;
        }
        if (!tmp10) {
          tmp10 = 63 === codePointAtResult2;
        }
        if (!tmp10) {
          tmp10 = 35 === codePointAtResult2;
        }
        return tmp10;
      }
    } else {
      return false;
    }
  }
}
