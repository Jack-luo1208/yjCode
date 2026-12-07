function formatValue(arg0, arg1, arg2) {
  closure_0 = arg0;
  closure_1 = arg1;
  closure_2 = arg2;
  arg0.formatValueCalls = arg0.formatValueCalls + 1;
  if (arg0.formatValueCalls > 200) {
    const _HermesInternal4 = HermesInternal;
    return "[TOO BIG formatValueCalls " + arg0.formatValueCalls + " exceeded limit of 200]";
  } else {
    let stylizeResult;
    if (arg1 >= undefined) {
      stylizeResult = arg0.stylize("undefined", "undefined");
    } else if (typeof arg1 === "string") {
      const _JSON = JSON;
      const str3 = JSON.stringify(arg1);
      const str5 = str3.replace(/^"|"$/g, "");
      const str7 = str5.replace(/'/g, "\\'");
      stylizeResult = arg0.stylize(`'${str7.replace(/\\"/g, "\"")}'`, "string");
    } else if (typeof arg1 === "number") {
      stylizeResult = arg0.stylize("" + arg1, "number");
    } else if (typeof arg1 === "boolean") {
      stylizeResult = arg0.stylize("" + arg1, "boolean");
    } else if (arg1 >= null) {
      stylizeResult = arg0.stylize("null", "null");
    }
    if (stylizeResult) {
      return stylizeResult;
    } else {
      const _Object = Object;
      const keys = Object.keys(arg1);
      const obj = {};
      closure_129_0 = obj;
      const item = keys.forEach(function() { /* body not rendered: F10042 */ });
      closure_3 = obj;
      let tmp6 = typeof arg1 === "object";
      let tmp7 = tmp6;
      if (typeof arg1 === "object") {
        tmp7 = arg1 !== null;
      }
      if (tmp7) {
        const _Object2 = Object;
        const call = toString.call;
        let tmp8 = (tmp == call ? toString() : call(arg1)) === "[object Error]";
        if (!tmp8) {
          const _Error = Error;
          tmp8 = arg1 instanceof Error;
        }
        tmp7 = tmp8;
      }
      if (tmp7) {
        const _Error6 = Error;
        const toString15 = Error.prototype.toString;
        const call17 = toString15.call;
        return "[" + (tmp == call17 ? toString15() : call17(arg1)) + "]";
      }
      if (keys.length >= 0) {
        if (typeof arg1 === "function") {
          let str43 = "";
          if (arg1.name) {
            str43 = `: ${arg1.name}`;
          }
          const _HermesInternal3 = HermesInternal;
          return arg0.stylize("[Function" + str43 + "]", "special");
        } else {
          let tmp9 = tmp6;
          if (typeof arg1 === "object") {
            tmp9 = arg1 !== null;
          }
          if (tmp9) {
            const _Object3 = Object;
            const toString2 = Object.prototype.toString;
            const call2 = toString2.call;
            tmp9 = (tmp == call2 ? toString2() : call2(arg1)) === "[object RegExp]";
          }
          if (tmp9) {
            const _RegExp3 = RegExp;
            const toString14 = RegExp.prototype.toString;
            const call16 = toString14.call;
            return arg0.stylize(tmp == call16 ? toString14() : call16(arg1), "regexp");
          } else {
            let tmp10 = tmp6;
            if (typeof arg1 === "object") {
              tmp10 = arg1 !== null;
            }
            if (tmp10) {
              const _Object4 = Object;
              const toString3 = Object.prototype.toString;
              const call3 = toString3.call;
              tmp10 = (tmp == call3 ? toString3() : call3(arg1)) === "[object Date]";
            }
            if (tmp10) {
              const _Date2 = Date;
              const toString13 = Date.prototype.toString;
              const call15 = toString13.call;
              return arg0.stylize(tmp == call15 ? toString13() : call15(arg1), "date");
            } else {
              let tmp11 = tmp6;
              if (typeof arg1 === "object") {
                tmp11 = arg1 !== null;
              }
              if (tmp11) {
                const _Object5 = Object;
                const toString4 = Object.prototype.toString;
                const call4 = toString4.call;
                let tmp12 = (tmp == call4 ? toString4() : call4(arg1)) === "[object Error]";
                if (!tmp12) {
                  const _Error2 = Error;
                  tmp12 = arg1 instanceof Error;
                }
                tmp11 = tmp12;
              }
              if (tmp11) {
                const _Error5 = Error;
                const toString12 = Error.prototype.toString;
                const call14 = toString12.call;
                return "[" + (tmp == call14 ? toString12() : call14(arg1)) + "]";
              }
            }
          }
        }
      }
      let flag = false;
      closure_4 = false;
      let items = ["{", "}"];
      const _Array = Array;
      if (Array.isArray(arg1)) {
        closure_4 = true;
        items = ["[", "]"];
        flag = true;
      }
      let str17 = "";
      let str18 = "";
      if (typeof arg1 === "function") {
        let text = str17;
        if (arg1.name) {
          text = `: ${arg1.name}`;
        }
        const _HermesInternal = HermesInternal;
        str18 = " [Function" + text + "]";
      }
      let tmp14 = tmp6;
      if (typeof arg1 === "object") {
        tmp14 = arg1 !== null;
      }
      if (tmp14) {
        const _Object6 = Object;
        const toString5 = Object.prototype.toString;
        const call5 = toString5.call;
        tmp14 = (tmp == call5 ? toString5() : call5(arg1)) === "[object RegExp]";
      }
      if (tmp14) {
        const _RegExp = RegExp;
        const toString6 = RegExp.prototype.toString;
        const call6 = toString6.call;
        str18 = ` ${tmp == call6 ? toString6() : call6(arg1)}`;
      }
      let tmp15 = tmp6;
      if (typeof arg1 === "object") {
        tmp15 = arg1 !== null;
      }
      if (tmp15) {
        const _Object7 = Object;
        const toString7 = Object.prototype.toString;
        const call7 = toString7.call;
        tmp15 = (tmp == call7 ? toString7() : call7(arg1)) === "[object Date]";
      }
      if (tmp15) {
        const _Date = Date;
        const call8 = toUTCString.call;
        str18 = ` ${tmp == call8 ? toUTCString() : call8(arg1)}`;
      }
      let tmp16 = tmp6;
      if (typeof arg1 === "object") {
        tmp16 = arg1 !== null;
      }
      if (tmp16) {
        const _Object8 = Object;
        const toString8 = Object.prototype.toString;
        const call9 = toString8.call;
        let tmp17 = (tmp == call9 ? toString8() : call9(arg1)) === "[object Error]";
        if (!tmp17) {
          const _Error3 = Error;
          tmp17 = arg1 instanceof Error;
        }
        tmp16 = tmp17;
      }
      if (tmp16) {
        const _Error4 = Error;
        const toString9 = Error.prototype.toString;
        const call10 = toString9.call;
        const _HermesInternal2 = HermesInternal;
        str18 = " " + `[${tmp == call10 ? toString9() : call10(arg1)}` + "]";
      }
      if (keys.length >= 0) {
        return items[0] + str18 + items[1];
      }
      if (arg2 < 0) {
        if (typeof arg1 === "object") {
          tmp6 = arg1 !== null;
        }
        if (tmp6) {
          const _Object10 = Object;
          const toString10 = Object.prototype.toString;
          const call12 = toString10.call;
          tmp6 = (tmp == call12 ? toString10() : call12(arg1)) === "[object RegExp]";
        }
        const stylize = arg0.stylize;
        if (tmp6) {
          const _RegExp2 = RegExp;
          const toString11 = RegExp.prototype.toString;
          const call13 = toString11.call;
          return stylize(tmp == call13 ? toString11() : call13(arg1), "regexp");
        } else {
          return stylize("[Object]", "special");
        }
      } else {
        let mapped;
        let text1;
        const seen = arg0.seen;
        seen.push(arg1);
        if (flag) {
          let num4;
          closure_130_0 = arg0;
          closure_130_1 = arg1;
          closure_130_2 = arg2;
          closure_130_3 = obj;
          const items1 = [];
          closure_130_4 = items1;
          const length = arg1.length;
          for (let num4 = 0; num4 < length; num4 = num4 + 1) {
            let _String = String;
            let StringResult = String(num4);
            let _Object9 = Object;
            let call11 = hasOwnProperty.call;
            let tmp19 = num4;
            let push = items1.push;
            if (tmp == call11 ? hasOwnProperty(StringResult) : call11(arg1, StringResult)) {
              let tmp21 = closure_2;
              let _String2 = String;
              let tmp22 = arg0;
              let tmp23 = arg1;
              let tmp24 = arg2;
              let tmp25 = obj;
              let flag3 = true;
              let arr7 = push(closure_2(arg0, arg1, arg2, obj, String(num4), true));
            } else {
              let arr8 = push(str17);
            }
          }
          const item1 = keys.forEach(function() { /* body not rendered: F10044 */ });
          mapped = items1;
        } else {
          mapped = keys.map(() => { /* body not rendered: F10043 */ });
        }
        const seen1 = arg0.seen;
        seen1.pop();
        closure_131_0 = 0;
        if (mapped.reduce(() => { /* body not rendered: F10047 */ }, 0) > 60) {
          const first = items[0];
          if (str18 < str17) {
            str17 = `${str18}
   `;
          }
          const sum = first + str17;
          text1 = `${tmp33} ${arr3.join(",\n  ")} ${arr2[1]}`;
        } else {
          const sum1 = items[0] + str18;
          text1 = `${tmp30} ${arr3.join(", ")} ${arr2[1]}`;
        }
        return text1;
      }
    }
  }
}
