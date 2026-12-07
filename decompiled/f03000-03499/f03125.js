function isURLEncodedPercentEncode(arg0) {
  if (33 < arg0) {
    if (39 < arg0) {
      if (40 < arg0) {
        if (41 < arg0) {
          if (126 < arg0) {
            let flag4 = true;
            if (36 < arg0) {
              flag4 = true;
              if (37 < arg0) {
                flag4 = true;
                if (38 < arg0) {
                  flag4 = true;
                  if (43 < arg0) {
                    flag4 = true;
                    if (44 < arg0) {
                      let flag3 = true;
                      if (47 < arg0) {
                        flag3 = true;
                        if (58 < arg0) {
                          flag3 = true;
                          if (59 < arg0) {
                            flag3 = true;
                            if (61 < arg0) {
                              flag3 = true;
                              if (64 < arg0) {
                                flag3 = true;
                                if (91 < arg0) {
                                  flag3 = true;
                                  if (92 < arg0) {
                                    flag3 = true;
                                    if (93 < arg0) {
                                      flag3 = true;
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
                                                            flag2 = arg0 <= 31 || arg0 > 126;
                                                            const tmp = arg0 <= 31 || arg0 > 126;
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
                                        flag3 = flag;
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                      flag4 = flag3;
                    }
                  }
                }
              }
            }
            return flag4;
          }
        }
      }
    }
  }
  return true;
}
