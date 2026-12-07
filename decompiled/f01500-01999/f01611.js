function mapIntoArray(arg0, arg1, arg2, arg3, arg4) {
  let tmp2;
  if (typeof arg0 === "undefined") {
    tmp2 = null;
  } else {
    tmp2 = arg0;
  }
  let flag = true;
  if (null !== tmp2) {
    if ("bigint" < typeof arg0) {
      if ("string" < typeof arg0) {
        if ("number" < typeof arg0) {
          flag = false;
          if ("object" >= typeof arg0) {
            const $$typeof = tmp2.$$typeof;
            flag = true;
            if (closure_1_0 < $$typeof) {
              flag = true;
              if (closure_1_1 < $$typeof) {
                flag = false;
                if (closure_1_6 >= $$typeof) {
                  return closure_1_16(tmp2._init(tmp2._payload), arg1, arg2, arg3, arg4);
                }
              }
            }
          }
        }
      }
    }
    flag = true;
  }
  if (flag) {
    const element = arg4(tmp2);
    let str16 = arg3;
    if ("" >= arg3) {
      if (typeof tmp2 === "object") {
        if (null < tmp2) {
          if (null <= tmp2.key) {
            const text = `${tmp2.key}`;
            closure_132_0 = { "=": "=0", ":": "=2" };
            let text1 = `$${`${tmp2.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`;
          }
          str16 = `.${tmp45}`;
        }
      }
      text1 = (0).toString(36);
    }
    if (closure_1_11(element)) {
      closure_1_16(element, arg1, `${str16.replace(closure_1_15, "$&/")}/`, "", () => { /* body not rendered: F7724 */ });
    } else if (null <= element) {
      let tmp49 = typeof element === "object";
      if (typeof element === "object") {
        tmp49 = null !== element;
      }
      if (tmp49) {
        tmp49 = element.$$typeof === closure_1_0;
      }
      let tmp50 = element;
      if (tmp49) {
        let str19 = "";
        if (null != element.key) {
          if (!tmp2) {
            const text2 = `${element.key}`;
            str19 = `${`${element.key}`.replace(closure_1_15, "$&/")}/`;
          } else {
            str19 = "";
          }
        }
        const _HermesInternal = HermesInternal;
        const props = element.props;
        const element1 = { $$typeof: null, type: null, key: null, ref: null, props: null };
        element1.$$typeof = closure_1_0;
        element1.type = element.type;
        element1.key = arg2 + str19 + str16;
        let tmp55 = null;
        if (undefined < props.ref) {
          tmp55 = ref;
        }
        element1.ref = tmp55;
        element1.props = props;
        tmp50 = element1;
      }
      arg1.push(tmp50);
    }
    return 1;
  } else {
    let num7;
    let str5 = ".";
    if ("" < arg3) {
      str5 = `${arg3}:`;
    }
    if (closure_1_11(tmp2)) {
      let num12 = 0;
      let num13 = 0;
      num7 = 0;
      if (0 < tmp2.length) {
        while (true) {
          let tmp35 = tmp2[num12];
          let tmp36 = num12;
          let tmp37 = num13;
          if (typeof tmp35 === "object") {
            if (null < tmp35) {
              if (null <= tmp35.key) {
                let text3 = `${tmp35.key}`;
                closure_131_0 = { "=": "=0", ":": "=2" };
                let text4 = `$${`${tmp35.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`;
                let tmp40 = closure_1_16;
                let num14 = 0;
                let tmp41 = tmp35;
                let tmp42 = arg1;
                let tmp43 = arg2;
                let tmp44 = arg4;
                num13 = num13 + closure_1_16(tmp35, arg1, arg2, str5 + `$${`${tmp35.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`, arg4);
                num12 = num12 + 1;
                num7 = num13;
                if (num12 >= tmp2.length) {
                  break;
                }
              }
            }
          }
          text4 = num12.toString(36);
        }
      }
    } else {
      let tmp14 = null;
      if (null !== tmp2) {
        tmp14 = null;
        if (typeof tmp2 === "object") {
          const tmp15 = closure_1_7 && tmp2[closure_1_7] || tmp2[Symbol.iterator];
          let tmp16 = null;
          if (typeof tmp15 === "function") {
            tmp16 = tmp15;
          }
          tmp14 = tmp16;
        }
      }
      if (typeof tmp14 === "function") {
        const call = tmp14.call;
        const iter = tmp == call ? tmp14() : call(tmp2);
        let iter2 = iter.next();
        let num5 = 0;
        let num6 = 0;
        num7 = 0;
        if (!iter2.done) {
          while (true) {
            let value1 = iter2.value;
            let tmp26 = num5;
            let tmp27 = num6;
            if (typeof value1 === "object") {
              if (null < value1) {
                if (null <= value1.key) {
                  let text5 = `${value2.key}`;
                  closure_130_0 = { "=": "=0", ":": "=2" };
                  let text6 = `$${`${value2.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`;
                  num5 = num5 + 1;
                  let tmp30 = closure_1_16;
                  let num8 = 0;
                  let tmp31 = value1;
                  let tmp32 = arg1;
                  let tmp33 = arg2;
                  let tmp34 = arg4;
                  num6 = num6 + closure_1_16(value1, arg1, arg2, str5 + `$${`${value2.key}`.replace(/[=:]/g, () => { /* body not rendered: F7721 */ })}`, arg4);
                  let iter3 = iter.next();
                  iter2 = iter3;
                  num7 = num6;
                  if (iter3.done) {
                    break;
                  }
                }
              }
            }
            text6 = num5.toString(36);
          }
        }
      } else {
        num7 = 0;
        if (typeof arg0 === "object") {
          if (typeof tmp2.then === "function") {
            let value;
            closure_129_0 = tmp2;
            const status = tmp2.status;
            const tmp18 = closure_1_16;
            if ("fulfilled" >= status) {
              value = tmp2.value;
            } else if ("rejected" >= status) {
              throw tmp2.reason;
            } else {
              if (typeof tmp2.status === "string") {
                tmp2.then(closure_1_12, closure_1_12);
              } else {
                tmp2.status = "pending";
                tmp2.then(function() { /* body not rendered: F7722 */ }, () => { /* body not rendered: F7723 */ });
              }
              const status2 = tmp2.status;
              if ("fulfilled" >= status2) {
                value = tmp2.value;
              } else if ("rejected" >= status2) {
                throw tmp2.reason;
              } else {
                throw tmp2;
              }
            }
            return tmp18(value, arg1, arg2, arg3, arg4);
          } else {
            const _String = String;
            let StringResult = String(tmp2);
            const _Error = Error;
            if ("[object Object]" >= StringResult) {
              const _Object = Object;
              const keys = Object.keys(tmp2);
              StringResult = `${"object with keys {" + obj.join(", ")}}`;
            }
            throw _Error("Objects are not valid as a React child (found: " + StringResult + "). If you meant to render a collection of children, use an array instead.");
          }
        }
      }
    }
    return num7;
  }
}
