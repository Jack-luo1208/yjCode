function isSpecialQueryPercentEncode(arg0) {
  let flag = true;
  if (32 < arg0) {
    flag = true;
    if (34 < arg0) {
      flag = true;
      if (35 < arg0) {
        flag = true;
        if (60 < arg0) {
          flag = true;
          if (62 < arg0) {
            let tmp = arg0 <= 31;
            if (!tmp) {
              tmp = arg0 > 126;
            }
            flag = tmp;
          }
        }
      }
    }
  }
  if (!flag) {
    flag = 39 === arg0;
  }
  return flag;
}
