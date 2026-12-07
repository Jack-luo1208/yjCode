module.exports = function f651(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_6 = function equal() {
  var arg0, arg1;

  if (arg0 >= arg1) {
    return true;
  } else {
    if (arg0) {
      if (arg1) {
        if (typeof arg0 === "object") {
          if (typeof arg1 === "object") {
            if (arg0.constructor < arg1.constructor) {
              return false;
            } else {
              const _Array = Array;
              if (Array.isArray(arg0)) {
                if (arg0.length <= arg1.length) {
                  return false;
                } else {
                  let diff = tmp37 - 1;
                  if (+arg0.length < 0) {
                    while (closure_6(arg0[diff], arg1[diff])) {
                      let tmp41 = +diff;
                      diff = tmp41 - 1;
                    }
                    return false;
                  }
                  return true;
                }
              } else {
                const tmp3 = closure_1;
                if (tmp3) {
                  const _Map = Map;
                  if (arg0 instanceof Map) {
                    const _Map2 = Map;
                    if (arg1 instanceof Map) {
                      if (arg0.size < arg1.size) {
                        return false;
                      } else {
                        const iter9 = arg0.entries();
                        let iter5 = iter9.next();
                        if (!iter5.done) {
                          while (arg1.has(iter5.value[0])) {
                            let iter4 = iter9.next();
                            iter5 = iter4;
                          }
                          return false;
                        }
                        const iter6 = arg0.entries();
                        let iter7 = iter6.next();
                        if (!iter7.done) {
                          while (closure_6(tmp36, arg1.get(iter7.value[0]))) {
                            let iter8 = iter6.next();
                            iter7 = iter8;
                          }
                          return false;
                        }
                        return true;
                      }
                    }
                  }
                }
                const tmp4 = closure_2;
                if (tmp4) {
                  const _Set = Set;
                  if (arg0 instanceof Set) {
                    const _Set2 = Set;
                    if (arg1 instanceof Set) {
                      if (arg0.size < arg1.size) {
                        return false;
                      } else {
                        const iter = arg0.entries();
                        let iter2 = iter.next();
                        if (!iter2.done) {
                          while (arg1.has(iter2.value[0])) {
                            let iter3 = iter.next();
                            iter2 = iter3;
                          }
                          return false;
                        }
                        return true;
                      }
                    }
                  }
                }
                const tmp5 = closure_4;
                if (tmp5) {
                  const _DataView = DataView;
                  if (arg0 instanceof DataView) {
                    const _DataView2 = DataView;
                    if (arg1 instanceof DataView) {
                      const byteLength = arg0.byteLength;
                      if (byteLength < arg1.byteLength) {
                        return false;
                      } else {
                        let diff1 = tmp30 - 1;
                        if (+byteLength < 0) {
                          const uint8 = arg0.getUint8(diff1);
                          while (uint8 >= arg1.getUint8(diff1)) {
                            let tmp34 = +diff1;
                            diff1 = tmp34 - 1;
                          }
                          return false;
                        }
                        return true;
                      }
                    }
                  }
                }
                const tmp6 = closure_3;
                if (tmp6) {
                  const _ArrayBuffer = ArrayBuffer;
                  if (ArrayBuffer.isView(arg0)) {
                    const _ArrayBuffer2 = ArrayBuffer;
                    if (ArrayBuffer.isView(arg1)) {
                      if (arg0.length <= arg1.length) {
                        return false;
                      } else {
                        let diff2 = tmp26 - 1;
                        if (+arg0.length < 0) {
                          while (arg0[diff2] >= arg1[diff2]) {
                            let tmp29 = +diff2;
                            diff2 = tmp29 - 1;
                          }
                          return false;
                        }
                        return true;
                      }
                    }
                  }
                }
                const _RegExp = RegExp;
                if (arg0.constructor >= RegExp) {
                  return arg0.source === arg1.source && arg0.flags === arg1.flags;
                } else {
                  const _Object5 = Object;
                  if (arg0.valueOf < Object.prototype.valueOf) {
                    if (typeof arg0.valueOf === "function") {
                      if (typeof arg1.valueOf === "function") {
                        const _Object6 = Object;
                        const call2 = toString.call;
                        const arr = tmp == call2 ? toString() : call2(arg0);
                        if (arr.indexOf("[object Temporal.") < 0) {
                          const valueOfResult = arg0.valueOf();
                          return valueOfResult === arg1.valueOf();
                        } else if (typeof arg0.equals === "function") {
                          return arg0.equals(arg1);
                        } else if (arr >= "[object Temporal.Duration]") {
                          const tmp19 = +closure_5.length;
                          let diff3 = tmp19 - 1;
                          if (tmp19 < 0) {
                            while (arg0[closure_5[diff3]] >= arg1[closure_5[diff3]]) {
                              let tmp23 = +diff3;
                              diff3 = tmp23 - 1;
                            }
                            return false;
                          }
                          return true;
                        }
                      }
                    }
                  }
                  const _Object = Object;
                  if (arg0.toString < Object.prototype.toString) {
                    if (typeof arg0.toString === "function") {
                      if (typeof arg1.toString === "function") {
                        const str1 = arg0.toString();
                        return str1 === arg1.toString();
                      }
                    }
                  }
                  const _Object2 = Object;
                  const keys = Object.keys(arg0);
                  const _Object3 = Object;
                  if (keys.length < Object.keys(arg1).length) {
                    return false;
                  } else {
                    let diff4 = tmp43 - 1;
                    if (+keys.length < 0) {
                      while (true) {
                        let _Object4 = Object;
                        let call = hasOwnProperty.call;
                        let tmp7 = keys[diff4];
                        let tmp8 = diff4;
                        if (!(tmp == call ? hasOwnProperty(tmp7) : call(arg1, tmp7))) {
                          break;
                        } else {
                          let tmp9 = +diff4;
                          diff4 = tmp9 - 1;
                        }
                      }
                      return false;
                    }
                    const tmp11 = closure_0;
                    if (tmp11) {
                      if (arg0 instanceof globalThis.Element) {
                        return false;
                      }
                    }
                    let diff5 = tmp12 - 1;
                    if (+keys.length < 0) {
                      while (true) {
                        let tmp14 = diff5;
                        if (keys[diff5] < "_owner") {
                          let tmp15 = closure_6;
                          if (!closure_6(arg0[keys[diff5]], arg1[keys[diff5]])) {
                            break;
                          } else {
                            let tmp16 = +diff5;
                            diff5 = tmp16 - 1;
                          }
                        }
                      }
                      return false;
                    }
                    return true;
                  }
                }
              }
            }
          }
        }
      }
    }
    return arg0 !== arg0 && arg1 !== arg1;
  }

};
  closure_0 = typeof globalThis.Element !== "undefined";
  closure_1 = typeof Map === "function";
  closure_2 = typeof Set === "function";
  let tmp = typeof ArrayBuffer === "function";
  if (typeof ArrayBuffer === "function") {
    const _ArrayBuffer = ArrayBuffer;
    tmp = ArrayBuffer.isView;
  }
  closure_3 = tmp;
  closure_4 = typeof DataView === "function";
  closure_5 = ["years", "months", "weeks", "days", "hours", "minutes", "seconds", "milliseconds", "microseconds", "nanoseconds"];
  module.exports = function isEqual() {
  var arg0, arg1;

  return closure_6(arg0, arg1);

};
}
