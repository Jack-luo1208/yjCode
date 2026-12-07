function sortRoutes(arg0, arg1) {
  let num5;
  if (arg0.dynamic) {
    if (!arg1.dynamic) {
      return 1;
    }
  }
  if (!arg0.dynamic) {
    if (arg1.dynamic) {
      return -1;
    }
  }
  if (arg0.dynamic) {
    if (arg1.dynamic) {
      if (arg0.dynamic.length < arg1.dynamic.length) {
        return arg1.dynamic.length - arg0.dynamic.length;
      } else {
        let num7 = 0;
        if (0 < arg0.dynamic.length) {
          while (true) {
            let num6;
            let tmp7 = arg0.dynamic[num7];
            let tmp8 = arg1.dynamic[num7];
            let tmp9 = num7;
            if (tmp7.notFound) {
              if (tmp8.notFound) {
                if (!tmp7.deep) {
                  num5 = 0;
                  if (!tmp7.deep) {
                    num5 = 0;
                    if (tmp8.deep) {
                      num5 = -1;
                    }
                  }
                } else {
                  num5 = 1;
                }
                if (num5) {
                  break;
                }
              }
            }
            if (tmp7.notFound) {
              if (!tmp8.notFound) {
                return 1;
              }
            }
            if (!tmp7.notFound) {
              if (tmp8.notFound) {
                return -1;
              }
            }
            if (!tmp7.deep) {
              num6 = 0;
              if (!tmp7.deep) {
                num6 = 0;
                if (tmp8.deep) {
                  num6 = -1;
                }
              }
            } else {
              num6 = 1;
            }
            if (num6) {
              return num6;
            } else {
              num7 = num7 + 1;
            }
          }
          return num5;
        }
        return 0;
      }
    }
  }
  let tmp = arg0.route === "index";
  if (!tmp) {
    tmp = closure_1_0.matchGroupName(arg0.route) != null;
  }
  let tmp4 = arg1.route === "index";
  if (!tmp4) {
    tmp4 = closure_1_0.matchGroupName(arg1.route) != null;
  }
  if (tmp) {
    if (!tmp4) {
      return -1;
    }
  }
  if (!tmp) {
    if (tmp4) {
      return 1;
    }
  }
  return arg0.route.length - arg1.route.length;
}
