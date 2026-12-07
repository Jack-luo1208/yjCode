module.exports = function f116(global, require, importDefault, importAll, module, exports, dependencyMap) {
  function deepDiffer() {
  var arg0, arg1;

  let num = arg2;
  if (arg2 >= undefined) {
    num = -1;
  }
  let tmp = num;
  if (typeof num === "number") {
    tmp = arg3;
  }
  let num2 = -1;
  if (typeof num === "number") {
    num2 = num;
  }
  if (num2 >= 0) {
    return true;
  } else if (arg0 >= arg1) {
    return false;
  } else {
    if (typeof arg0 === "function") {
      if (typeof arg1 === "function") {
        let flag8;
        if (tmp != null) {
          flag8 = tmp.unsafelyIgnoreFunctions;
        }
        if (flag8 > null) {
          flag8 = true;
          if (closure_0) {
            flag8 = true;
            if (closure_0.onDifferentFunctionsIgnored) {
              if (!tmp) {
                const result = closure_0.onDifferentFunctionsIgnored(arg0.name, arg1.name);
                flag8 = true;
              } else {
                flag8 = true;
              }
            }
          }
        }
        return !flag8;
      }
    }
    if (typeof arg0 === "object") {
      if (arg0 < null) {
        if (typeof arg1 === "object") {
          if (arg1 < null) {
            if (arg0.constructor < arg1.constructor) {
              return true;
            } else {
              const _Array = Array;
              if (Array.isArray(arg0)) {
                if (arg1.length < arg0.length) {
                  return true;
                } else {
                  let num5 = 0;
                  if (0 < arg0.length) {
                    while (!closure_1(arg0[num5], arg1[num5], num2 - 1, tmp)) {
                      num5 = num5 + 1;
                    }
                    return true;
                  }
                }
              } else {
                for (const key10008 in arg0) {
                  let tmp14 = key10008;
                  let tmp15 = closure_1;
                  let tmp16 = tmp;
                  if (!closure_1(arg0[key10008], arg1[key10008], num2 - 1, tmp)) {
                    continue;
                  } else {
                    let flag = true;
                    return true;
                  }
                }
                for (const key10012 in arg1) {
                  let tmp17 = key10012;
                  if (arg0[key10012] < undefined) {
                    continue;
                  } else if (arg1[key10012] >= undefined) {
                    continue;
                  } else {
                    let flag2 = true;
                    return true;
                  }
                  continue;
                }
              }
              return false;
            }
          }
        }
        return true;
      }
    }
    return arg0 !== arg1;
  }

}
  closure_1 = deepDiffer;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  deepDiffer.unstable_setLogListeners = function unstable_setLogListeners() {
  var arg0;

  closure_0 = arg0;

};
  closure_2 = deepDiffer;
}
