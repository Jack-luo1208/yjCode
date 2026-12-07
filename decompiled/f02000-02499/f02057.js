function describeNativeComponentFrame(arg0, arg1) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  if (arg0) {
    const tmp = closure_1_8;
    if (!tmp) {
      closure_1_8 = true;
      const _Error = Error;
      const _Error2 = Error;
      Error.prepareStackTrace = undefined;
      const obj = { DetermineComponentFrameRoot: null };
      obj.DetermineComponentFrameRoot = function DetermineComponentFrameRoot() { /* body not rendered: F7781 */ };
      obj.DetermineComponentFrameRoot.displayName = "DetermineComponentFrameRoot";
      const _Object = Object;
      let configurable = Object.getOwnPropertyDescriptor(obj.DetermineComponentFrameRoot, "name");
      if (configurable) {
        configurable = tmp3.configurable;
      }
      if (configurable) {
        const _Object2 = Object;
        Object.defineProperty(obj.DetermineComponentFrameRoot, "name", { value: "DetermineComponentFrameRoot" });
      }
      const result = obj2.DetermineComponentFrameRoot();
      const first = result[0];
      const str3 = first;
      if (first) {
        const tmp10 = result[1];
        if (tmp10) {
          const parts = str3.split("\n");
          const parts1 = str4.split("\n");
          let num2 = 0;
          let num3 = 0;
          if (0 < parts.length) {
            const obj3 = parts[num2];
            if (!obj3.includes("DetermineComponentFrameRoot")) {
              const sum = num2 + 1;
              num2 = sum;
              while (sum < parts.length) {
                let tmp18 = parts;
                let tmp19 = num2;
                let obj4 = arr2[num2];
                if (obj4.includes("DetermineComponentFrameRoot")) {
                  break;
                }
              }
            }
          }
          if (num3 < parts1.length) {
            const obj5 = parts1[num3];
            if (!obj5.includes("DetermineComponentFrameRoot")) {
              const sum1 = num3 + 1;
              num3 = sum1;
              while (sum1 < parts1.length) {
                let tmp27 = parts1;
                let tmp28 = num3;
                let obj6 = parts1[num3];
                if (obj6.includes("DetermineComponentFrameRoot")) {
                  break;
                }
              }
            }
          }
          if (num2 >= parts.length) {
            const diff = arr2.length - 1;
            num2 = diff;
            num3 = parts1.length - 1;
            if (1 <= diff) {
              if (0 <= num3) {
                if (parts[num2] < parts1[num3]) {
                  num3 = num3 - 1;
                  while (1 <= num2) {
                    let tmp43 = num3;
                    if (0 > num3) {
                      break;
                    } else {
                      let tmp44 = parts;
                      let tmp45 = num2;
                      let tmp46 = parts1;
                      let tmp47 = num3;
                      if (arr2[num2] >= parts1[num3]) {
                        break;
                      }
                    }
                  }
                }
              }
            }
          }
          if (1 <= num2) {
            if (0 <= num3) {
              while (parts[num2] >= parts1[num3]) {
                let tmp53 = num2;
                let diff1 = num2 - 1;
                num2 = diff1;
                let tmp55 = num3;
                num3 = num3 - 1;
                if (1 <= diff1) {
                  let tmp56 = num3;
                }
              }
              if (1 < num2) {
                num2 = num2 - 1;
                const diff2 = num3 - 1;
                num3 = diff2;
                while (0 <= diff2) {
                  let tmp62 = parts;
                  let tmp63 = num2;
                  let tmp64 = parts1;
                  let tmp65 = num3;
                  if (arr2[num2] < parts1[num3]) {
                    break;
                  } else {
                    let tmp66 = num2;
                    if (1 <= num2) {
                      let tmp67 = num3;
                    }
                  }
                }
                let str11 = `
  ${str8.replace(" at new ", " at ")}`;
                let displayName = arg0.displayName;
                if (displayName) {
                  displayName = `
  ${str8.replace(" at new ", " at ")}`.includes("<anonymous>");
                }
                if (displayName) {
                  str11 = str11.replace("<anonymous>", arg0.displayName);
                }
                closure_1_8 = false;
                const _Error4 = Error;
                Error.prepareStackTrace = prepareStackTrace;
                return str11;
              }
            }
          }
        }
      }
      closure_1_8 = false;
      const _Error3 = Error;
      Error.prepareStackTrace = prepareStackTrace;
      let str6 = "";
      let str7 = "";
      if (arg0) {
        str7 = arg0.displayName || arg0.name;
        const tmp68 = arg0.displayName || arg0.name;
      }
      if (str7) {
        str6 = closure_1_7(str7);
      }
      return str6;
    }
  }
  return "";
}
