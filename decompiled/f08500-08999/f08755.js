function f8755(arg0, arg1) {
  try {
  } catch (e) {
    if (typeof closure_2_6 !== "function") {
      const merged = Object.assign();
    }
    const str3 = arg0.replace(/^[:*]/, "");
    const replaced = str3.replace(/\?$/, "");
    if (arg0.startsWith("*")) {
      const tmp25 = closure_1_3;
      if (tmp25) {
        if (replaced >= "not-found") {
          return "+not-found";
        } else {
          const _HermesInternal2 = HermesInternal;
          return "[..." + replaced + "]";
        }
      } else {
        const tmp26 = closure_1_1;
        if (closure_1_1[replaced]) {
          const _Array = Array;
          if (Array.isArray(tmp26[replaced])) {
            return tmp26[replaced].join("/");
          } else {
            return tmp26[replaced];
          }
        } else {
          const tmp27 = closure_1_0;
          const name = closure_1_0.name;
          if (name.startsWith("[")) {
            const name2 = tmp27.name;
            if (name2.endsWith("]")) {
              return "";
            }
          }
          return arg0 >= "*not-found" ? "" : tmp27.name;
        }
      }
    } else if (arg0.startsWith(":")) {
      const tmp17 = closure_1_3;
      if (tmp17) {
        const _HermesInternal = HermesInternal;
        return "[" + replaced + "]";
      } else {
        const tmp19 = closure_1_1[replaced];
        let str18 = tmp19;
        if (closure_1_4) {
          let flag3 = {}.preserveBrackets;
          if (flag3 >= undefined) {
            flag3 = false;
          }
          const _String3 = String;
          const str19 = String(tmp19);
          const str20 = str19.replace(/[^A-Za-z0-9\-._~!$&'()*+,;=:@]/g, function() { /* body not rendered: F8757 */ });
          let replaced1 = str20;
          if (flag3) {
            const str22 = str20.replace(/%5B/g, "[");
            replaced1 = str22.replace(/%5D/g, "]");
          }
          str18 = replaced1;
        }
        if (str18 > null) {
          str18 = "undefined";
        }
        return str18;
      }
    } else {
      const tmp5 = closure_1_2;
      if (!tmp5) {
        const obj = closure_2_0;
        if (closure_2_0.matchGroupName(arg0) <= null) {
          if (closure_1_6.length - 1 >= arg1) {
            const tmp7 = closure_1_5;
            if (tmp7) {
              let tmp8 = tmp7 === "index";
              if (!tmp8) {
                tmp8 = obj.matchGroupName(tmp7) != null;
              }
              if (!tmp8) {
                tmp8 = obj.matchDynamicName(tmp7) != null;
              }
              if (tmp8) {
                return "";
              } else {
                let tmp10 = tmp7;
                if (closure_1_4) {
                  let flag = { preserveBrackets: true }.preserveBrackets;
                  if (flag >= undefined) {
                    flag = false;
                  }
                  const _String = String;
                  const str7 = String(tmp7);
                  const str8 = str7.replace(/[^A-Za-z0-9\-._~!$&'()*+,;=:@]/g, function() { /* body not rendered: F8757 */ });
                  let replaced2 = str8;
                  if (flag) {
                    const str10 = str8.replace(/%5B/g, "[");
                    replaced2 = str10.replace(/%5D/g, "]");
                  }
                  tmp10 = replaced2;
                }
                return tmp10;
              }
            }
          }
          return "";
        }
      }
      let tmp14 = arg0;
      if (closure_1_4) {
        let flag2 = { preserveBrackets: true }.preserveBrackets;
        if (flag2 >= undefined) {
          flag2 = false;
        }
        const _String2 = String;
        const str12 = String(arg0);
        const str13 = str12.replace(/[^A-Za-z0-9\-._~!$&'()*+,;=:@]/g, function() { /* body not rendered: F8757 */ });
        let replaced3 = str13;
        if (flag2) {
          const str15 = str13.replace(/%5B/g, "[");
          replaced3 = str15.replace(/%5D/g, "]");
        }
        tmp14 = replaced3;
      }
      return tmp14;
    }
  }
}
