function isUserinfoPercentEncode(arg0) {
  if (47 < arg0) {
    if (58 < arg0) {
      if (59 < arg0) {
        if (61 < arg0) {
          if (64 < arg0) {
            if (91 < arg0) {
              if (92 < arg0) {
                if (93 < arg0) {
                  if (124 < arg0) {
                    let flag = true;
                    if (63 < arg0) {
                      flag = true;
                      if (94 < arg0) {
                        flag = true;
                        if (96 < arg0) {
                          flag = true;
                          if (123 < arg0) {
                            flag = true;
                            if (125 < arg0) {
                              let flag2 = true;
                              if (32 < arg0) {
                                flag2 = true;
                                if (34 < arg0) {
                                  flag2 = true;
                                  if (35 < arg0) {
                                    flag2 = true;
                                    if (60 < arg0) {
                                      flag2 = true;
                                      if (62 < arg0) {
                                        let tmp = arg0 <= 31;
                                        if (!tmp) {
                                          tmp = arg0 > 126;
                                        }
                                        flag2 = tmp;
                                      }
                                    }
                                  }
                                }
                              }
                              flag = flag2;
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
        }
      }
    }
  }
  return true;
}
