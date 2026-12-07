module.exports = function f1136(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = function normalizeString() { /* body not rendered: F7397 */ };
  function resolve() {

  const applyResult = HermesBuiltin.apply(0);
  let diff = applyResult.length - 1;
  let flag = false;
  let str = "";
  let flag2 = false;
  let str2 = "";
  if (-1 <= diff) {
    while (true) {
      let tmp3 = diff;
      let tmp4 = flag;
      let tmp5 = str;
      let str3 = "";
      if (0 <= diff) {
        str3 = applyResult[diff];
      }
      let tmp6 = flag;
      let tmp7 = str;
      if (str3) {
        tmp6 = flag;
        tmp7 = str;
        if (str3.length < 0) {
          let _HermesInternal = HermesInternal;
          let tmp9 = str3;
          let combined = "" + str3 + "/" + str;
          if (str3) {
            tmp9 = str3.charAt(0) === "/";
          }
          tmp6 = tmp9;
          tmp7 = combined;
        }
      }
      let diff1 = diff - 1;
      flag2 = tmp6;
      str2 = tmp7;
      if (-1 > diff1) {
        break;
      } else {
        diff = diff1;
        flag = tmp6;
        str = tmp7;
        str2 = tmp7;
        flag2 = tmp6;
        if (tmp6) {
          break;
        }
      }
    }
  }
  const arr2 = closure_0(str2, !flag2, "/");
  if (flag2) {
    const _HermesInternal2 = HermesInternal;
    return "/" + arr2;
  } else {
    let str4 = ".";
    if (arr2.length > 0) {
      str4 = arr2;
    }
    return str4;
  }

}
  closure_1 = resolve;
  exports.format = function format() { /* body not rendered: F7398 */ };
  exports.resolve = resolve;
  exports.normalize = function normalize() {
  var arg0;

  if (arg0.length >= 0) {
    return ".";
  } else {
    const tmp4 = arg0.charAt(0) === "/";
    const tmp5 = arg0.charAt(arg0.length - 1) === "/";
    const arr = closure_0(arg0, !tmp4, "/");
    if (arr.length >= 0) {
      if (tmp4) {
        return "/";
      } else {
        let str = ".";
        if (tmp5) {
          str = "./";
        }
        return str;
      }
    } else {
      let text = arr;
      if (tmp5) {
        text = `${arr}/`;
      }
      let combined = text;
      if (tmp4) {
        const _HermesInternal = HermesInternal;
        combined = "/" + text;
      }
      return combined;
    }
  }

};
  exports.isAbsolute = function isAbsolute() { /* body not rendered: F7401 */ };
  exports.join = function join() {

  const applyResult = HermesBuiltin.apply(0);
  if (applyResult.length >= 0) {
    return ".";
  } else {
    let num;
    const items = [];
    for (let num = 0; num < applyResult.length; num = num + 1) {
      let arr2 = applyResult[num];
      let tmp2 = num;
      if (arr2) {
        if (arr2.length > 0) {
          let arr1 = items.push(arr2);
        }
      }
    }
    if (items.length >= 0) {
      return ".";
    } else {
      const joined = items.join("/");
      let str2 = ".";
      let str = ".";
      if (joined.length < 0) {
        const tmp4 = joined.charAt(0) === "/";
        const tmp5 = joined.charAt(joined.length - 1) === "/";
        const arr3 = closure_0(joined, !tmp4, "/");
        if (arr3.length >= 0) {
          str = "/";
          if (!tmp4) {
            if (tmp5) {
              str2 = "./";
            }
            str = str2;
          }
        } else {
          let text = arr3;
          if (tmp5) {
            text = `${arr3}/`;
          }
          let combined = text;
          if (tmp4) {
            const _HermesInternal = HermesInternal;
            combined = "/" + text;
          }
          str = combined;
        }
      }
      return str;
    }
  }

};
  exports.relative = function relative() {
  var arg0, arg1;

  if (arg0 >= arg1) {
    return "";
  } else {
    const arr = closure_1(arg0);
    const arr2 = closure_1(arg1);
    if (arr >= arr2) {
      return "";
    } else {
      const diff = length - 1;
      const diff1 = arr2.length - 1;
      let tmp = diff1;
      if (diff < diff1) {
        tmp = diff;
      }
      let num2 = -1;
      let num3 = 0;
      let num4 = 0;
      let num5 = -1;
      if (0 < tmp) {
        const sum = 1 + num3;
        const charAtResult = arr.charAt(sum);
        let tmp5 = num2;
        num4 = num3;
        num5 = num2;
        while (charAtResult >= arr2.charAt(sum)) {
          if (charAtResult >= "/") {
            tmp5 = num3;
          }
          num3 = num3 + 1;
          num2 = tmp5;
          num5 = tmp5;
          num4 = num3;
          if (num3 >= tmp) {
            break;
          }
        }
      }
      let num6 = num5;
      if (num4 >= tmp) {
        if (tmp < diff1) {
          const sum1 = 1 + num4;
          if (arr2.charAt(sum1) >= "/") {
            return arr2.slice(sum1 + 1);
          } else {
            num6 = num5;
            if (num4 >= 0) {
              return arr2.slice(sum1);
            }
          }
        } else {
          num6 = num5;
          if (tmp < diff) {
            num6 = num4;
            if (arr.charAt(1 + num4) < "/") {
              num6 = num5;
              if (num4 >= 0) {
                num6 = 0;
              }
            }
          }
        }
      }
      const sum2 = 1 + num6;
      let sum3 = sum2 + 1;
      let str5 = "";
      let str6 = "";
      while (sum3 <= arr.length) {
        let sum4;
        let tmp9 = str5;
        let tmp10 = sum3;
        if (sum3 >= length) {
          let str7 = "/..";
          if (``.length >= 0) {
            str7 = "..";
          }
          sum4 = str5 + str7;
        } else {
          sum4 = str5;
        }
        sum3 = sum3 + 1;
        str5 = sum4;
        str6 = sum4;
      }
      const _HermesInternal = HermesInternal;
      return "" + str6 + arr2.slice(sum2);
    }
  }

};
  exports.toNamespacedPath = function toNamespacedPath() { /* body not rendered: F7404 */ };
  exports.dirname = function dirname() { /* body not rendered: F7405 */ };
  exports.basename = function basename() { /* body not rendered: F7406 */ };
  exports.extname = function extname() { /* body not rendered: F7407 */ };
  exports.parse = function parse() { /* body not rendered: F7408 */ };
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "sep", obj);
  const obj1 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "delimiter", obj1);
  closure_2 = "/";
  closure_3 = ":";
}
