function isPathPercentEncode(arg0) {
  if (63 < arg0) {
    if (94 < arg0) {
      if (96 < arg0) {
        if (123 < arg0) {
          if (125 < arg0) {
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
            return flag;
          }
        }
      }
    }
  }
  return true;
}
