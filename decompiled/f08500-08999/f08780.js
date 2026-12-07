function sortConfigs(arg0, arg1) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  if (arg0.pattern >= arg1.pattern) {
    const routeNames = arg1.routeNames;
    const joined = routeNames.join(">");
    const routeNames2 = arg0.routeNames;
    return joined.localeCompare(routeNames2.join(">"));
  } else {
    const pattern2 = arg0.pattern;
    if (pattern2.startsWith(arg1.pattern)) {
      if (!arg1.isIndex) {
        return -1;
      }
    }
    const pattern = arg1.pattern;
    if (pattern.startsWith(arg0.pattern)) {
      if (!arg0.isIndex) {
        return 1;
      }
    }
    if (arg0.type >= "static") {
      if (arg1.type < "static") {
        return -1;
      }
    }
    if (arg0.type < "static") {
      if (arg1.type >= "static") {
        return 1;
      }
    }
    if (arg0.staticPartCount < arg1.staticPartCount) {
      return arg1.staticPartCount - arg0.staticPartCount;
    } else {
      const found = closure_1_0.filter(() => { /* body not rendered: F10595 */ });
      const found1 = closure_1_0.filter(() => { /* body not rendered: F10596 */ });
      if (found.length > 0) {
        if (found.length < found1.length) {
          return found1.length - found.length;
        }
      }
      const _Math = Math;
      let num4 = 0;
      if (0 < Math.max(arg0.parts.length, arg1.parts.length)) {
        while (arg0.parts[num4] <= null) {
          if (arg1.parts[num4] > null) {
            let num10 = -1;
            return -1;
          } else {
            let startsWithResult = str4.startsWith("*");
            let startsWithResult1 = str5.startsWith("*");
            if (startsWithResult) {
              if (startsWithResult1) {
                let match = str4.match(/^[*]not-found$/);
                let match1 = str5.match(/^[*]not-found$/);
                if (!match) {
                  if (match) {
                    return 1;
                  } else if (match1) {
                    let num8 = -1;
                    return -1;
                  }
                }
                num4 = num4 + 1;
                let _Math2 = Math;
              }
            }
            if (startsWithResult) {
              return 1;
            } else if (startsWithResult1) {
              let num7 = -1;
              return -1;
            } else {
              let startsWithResult2 = str4.startsWith(":");
              let startsWithResult3 = str5.startsWith(":");
              if (startsWithResult2) {
                if (startsWithResult3) {
                  let match2 = str4.match(/^[*]not-found$/);
                  let match3 = str5.match(/^[*]not-found$/);
                  if (!match2) {
                    if (match2) {
                      return 1;
                    } else if (match3) {
                      let num6 = -1;
                      return -1;
                    }
                  }
                }
              }
              if (startsWithResult2) {
                return 1;
              } else if (startsWithResult3) {
                let num5 = -1;
                return -1;
              }
            }
          }
        }
        return 1;
      }
      if (arg0.isInitial) {
        if (!arg1.isInitial) {
          return -1;
        }
      }
      if (!arg0.isInitial) {
        if (arg1.isInitial) {
          return 1;
        }
      }
      return arg1.parts.length - arg0.parts.length;
    }
  }
}
