module.exports = function f141(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let getCurrentTime;
  closure_0 = function peek() { /* body not rendered: F2390 */ };
  closure_1 = function pop() { /* body not rendered: F2391 */ };
  closure_18 = function advanceTimers() {
  var arg0;

  let first = null;
  if (0 < closure_7.length) {
    first = closure_7[0];
  }
  if (null < first) {
    while (true) {
      let arr;
      let tmp2 = first;
      if (null >= first.callback) {
        let tmp7 = closure_1;
        let tmp8 = closure_7;
        let tmp9 = closure_1(closure_7);
        arr = closure_7;
        let first1 = null;
        if (0 < arr.length) {
          first1 = arr[0];
        }
        first = first1;
        if (null >= first1) {
          break;
        }
      } else if (first.startTime > arg0) {
        break;
      } else {
        let tmp11 = closure_1;
        let tmp12 = closure_7;
        let tmp13 = closure_1(closure_7);
        first.sortIndex = first.expirationTime;
        let tmp14 = closure_6;
        let length = closure_6.length;
        let arr1 = closure_6.push(first);
        arr = closure_7;
        if (0 < length) {
          while (true) {
            let tmp3 = length - 1 >>> 1;
            let tmp4 = tmp14[tmp3];
            let diff = tmp4.sortIndex - first.sortIndex;
            let tmp6 = length;
            if (0 >= diff) {
              diff = tmp4.id - first.id;
            }
            arr = tmp12;
            if (0 >= diff) {
              break;
            } else {
              tmp14[tmp3] = first;
              tmp14[length] = tmp4;
              arr = tmp12;
              length = tmp3;
              if (0 < tmp3) {
                continue;
              } else {
                break;
              }
              break;
            }
          }
        }
      }
      break;
    }
  }

};
  closure_19 = function handleTimeout() {
  var arg0;

  closure_13 = false;
  closure_18(arg0);
  const tmp2 = closure_12;
  if (!tmp2) {
    let first = null;
    if (0 < closure_6.length) {
      first = closure_6[0];
    }
    if (null < first) {
      closure_12 = true;
      const tmp8 = closure_20;
      if (!tmp8) {
        closure_20 = true;
        closure_25();
      }
    } else {
      let first1 = null;
      if (0 < closure_7.length) {
        first1 = closure_7[0];
      }
      if (null < first1) {
        closure_0 = closure_19;
        closure_21 = closure_15(() => { /* body not rendered: F7828 */ }, first1.startTime - arg0);
      }
    }
  }

};
  function shouldYieldToHost() {

  let flag = true;
  if (!closure_14) {
    let flag2 = true;
    if (5 > closure_2() - closure_22) {
      flag2 = false;
    }
    flag = flag2;
  }
  return flag;

}
  closure_23 = shouldYieldToHost;
  function performWorkUntilDeadline() {

  let flag3;
  let tmp22Result;
  closure_14 = false;
  const tmp = closure_20;
  if (tmp) {
    const tmp3 = closure_2();
    let tmp4 = tmp3;
    closure_22 = tmp3;
    closure_12 = false;
    const tmp5 = closure_13;
    if (tmp5) {
      closure_13 = false;
      closure_16(closure_21);
      closure_21 = -1;
    }
    closure_11 = true;
    const tmp9 = closure_10;
    closure_18(tmp4);
    const tmp15 = closure_0(closure_6);
    closure_9 = tmp15;
    let tmp18 = closure_0;
    const tmp13 = closure_0;
    if (null < tmp15) {
      if (tmp16.expirationTime <= tmp4) {
        while (true) {
          let tmp39;
          let tmp20 = closure_9;
          let tmp21 = closure_9;
          let callback = closure_9.callback;
          if (typeof callback === "function") {
            let tmp23 = closure_9;
            let tmp24 = closure_9;
            closure_9.callback = null;
            let tmp25 = closure_9;
            let tmp26 = closure_9;
            closure_10 = closure_9.priorityLevel;
            let tmp27 = callback;
            let tmp28 = closure_9;
            let tmp29 = closure_9;
            let tmp30 = tmp4;
            tmp22Result = tmp22(closure_9.expirationTime <= tmp4);
            let tmp32 = tmp22Result;
            let tmp33 = closure_2;
            tmp4 = closure_2();
            if (typeof tmp22Result === "function") {
              break;
            } else {
              let tmp67 = closure_9;
              let tmp68 = closure_9;
              let tmp69 = closure_0;
              let tmp70 = closure_6;
              if (closure_9 >= closure_0(closure_6)) {
                let tmp34 = closure_1;
                let tmp35 = closure_1(tmp70);
              }
              let tmp36 = closure_18;
              let tmp37 = tmp4;
              let tmp38 = closure_18(tmp4);
              tmp39 = tmp70;
            }
          } else {
            let tmp65 = closure_1;
            tmp39 = closure_6;
            let tmp66 = closure_1(closure_6);
          }
          let tmp40 = closure_0;
          let tmp41 = closure_0(tmp39);
          closure_9 = tmp41;
          tmp18 = closure_0;
          if (null < tmp41) {
            let tmp43 = tmp41;
            let tmp44 = tmp4;
            if (tmp42.expirationTime <= tmp4) {
              continue;
            } else {
              let tmp71 = closure_23;
              tmp18 = tmp40;
              let tmp58 = null;
              closure_9 = null;
              let tmp59 = tmp9;
              closure_10 = tmp9;
              closure_11 = false;
              let tmp60 = flag3;
              if (tmp60) {
                let tmp61 = closure_25;
                let tmp62 = closure_25();
              } else {
                closure_20 = false;
              }
            }
          }
        }
        closure_9.callback = tmp22Result;
        closure_18(tmp4);
        flag3 = true;
      } else {
        tmp18 = tmp13;
      }
    }
    if (null < closure_9) {
      flag3 = true;
    } else {
      const tmp18Result = tmp18(closure_7);
      if (null < tmp18Result) {
        closure_27(closure_19, tmp18Result.startTime - tmp4);
      }
      flag3 = false;
    }
  }

}
  closure_24 = performWorkUntilDeadline;
  closure_27 = function requestHostTimeout() {
  var arg0, arg1;

  closure_0 = arg0;
  closure_21 = closure_15(() => { /* body not rendered: F7828 */ }, arg1);

};
  if (typeof performance === "object") {
    const _performance2 = performance;
    if (typeof performance.now === "function") {
      const _performance = performance;
      closure_3 = performance;
      const getCurrentTime2 = function getCurrentTime() {

  return closure_3.now();

};
      closure_2 = getCurrentTime2;
      getCurrentTime = getCurrentTime2;
    }
    closure_6 = [];
    closure_7 = [];
    let num = 1;
    closure_8 = 1;
    closure_9 = null;
    let num2 = 3;
    closure_10 = 3;
    closure_11 = false;
    closure_12 = false;
    closure_13 = false;
    closure_14 = false;
    const _setTimeout = setTimeout;
    let _setTimeout1 = null;
    if (typeof setTimeout === "function") {
      _setTimeout1 = setTimeout;
    }
    closure_15 = _setTimeout1;
    const _clearTimeout = clearTimeout;
    let _clearTimeout1 = null;
    if (typeof clearTimeout === "function") {
      _clearTimeout1 = clearTimeout;
    }
    closure_16 = _clearTimeout1;
    const _setImmediate = setImmediate;
    let _setImmediate1 = null;
    if (typeof setImmediate !== "undefined") {
      _setImmediate1 = setImmediate;
    }
    closure_17 = _setImmediate1;
    closure_20 = false;
    closure_21 = -1;
    closure_22 = -1;
    if (typeof _setImmediate1 === "function") {
      closure_25 = function schedulePerformWorkUntilDeadline() {

  closure_17(closure_24);

};
    } else {
      const MessageChannel2 = globalThis.MessageChannel;
      if (typeof globalThis.MessageChannel !== "undefined") {
        const self = this;
        const self2 = this;
        const messageChannel = new globalThis.MessageChannel();
        closure_26 = messageChannel.port2;
        messageChannel.port1.onmessage = performWorkUntilDeadline;
        closure_25 = function schedulePerformWorkUntilDeadline() {

  closure_26.postMessage(null);

};
      } else {
        closure_25 = function schedulePerformWorkUntilDeadline() {

  closure_15(closure_24, 0);

};
      }
    }
    let num4 = 2;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler12 = globalThis.nativeRuntimeScheduler;
      num4 = globalThis.nativeRuntimeScheduler.unstable_UserBlockingPriority;
    }
    const nativeRuntimeScheduler2 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler13 = globalThis.nativeRuntimeScheduler;
      num2 = globalThis.nativeRuntimeScheduler.unstable_NormalPriority;
    }
    const nativeRuntimeScheduler3 = globalThis.nativeRuntimeScheduler;
    let num5 = 4;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler14 = globalThis.nativeRuntimeScheduler;
      num5 = globalThis.nativeRuntimeScheduler.unstable_LowPriority;
    }
    const nativeRuntimeScheduler4 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler15 = globalThis.nativeRuntimeScheduler;
      num = globalThis.nativeRuntimeScheduler.unstable_ImmediatePriority;
    }
    function unstable_scheduleCallback$1() {
  var arg0, arg1, arg2;

  const tmp = closure_2();
  let tmp2 = tmp;
  if (typeof arg2 === "object") {
    tmp2 = tmp;
    if (null < arg2) {
      const delay = arg2.delay;
      let sum = tmp;
      if (typeof delay === "number") {
        sum = tmp;
        if (0 < delay) {
          sum = tmp + delay;
        }
      }
      tmp2 = sum;
    }
  }
  let num = -1;
  if (1 < arg0) {
    if (2 >= arg0) {
      num = 250;
    } else if (5 >= arg0) {
      num = 1073741823;
    } else {
      num = 4 >= arg0 ? 10000 : 5000;
    }
  }
  const sum1 = tmp2 + num;
  const obj = { id: null, callback: arg1, priorityLevel: arg0, startTime: tmp2, expirationTime: sum1, sortIndex: -1 };
  const tmp5 = +closure_8;
  closure_8 = tmp5 + 1;
  obj.id = tmp5;
  if (tmp2 > tmp) {
    obj.sortIndex = tmp2;
    const arr = closure_7;
    let length2 = closure_7.length;
    closure_7.push(obj);
    if (0 < length2) {
      while (true) {
        let tmp15 = length2 - 1 >>> 1;
        let tmp16 = arr[tmp15];
        let diff = tmp16.sortIndex - obj.sortIndex;
        let tmp18 = length2;
        if (0 >= diff) {
          diff = tmp16.id - obj.id;
        }
        if (0 >= diff) {
          break;
        } else {
          arr[tmp15] = obj;
          arr[length2] = tmp16;
          length2 = tmp15;
          if (0 >= tmp15) {
            break;
          }
        }
      }
    }
    let first = null;
    if (0 < closure_6.length) {
      first = closure_6[0];
    }
    let tmp21 = null === first;
    if (tmp21) {
      let first1 = null;
      if (0 < arr.length) {
        first1 = arr[0];
      }
      tmp21 = obj === first1;
    }
    if (tmp21) {
      const tmp23 = closure_13;
      if (tmp23) {
        closure_16(closure_21);
        closure_21 = -1;
      } else {
        closure_13 = true;
      }
      closure_0 = closure_19;
      closure_21 = closure_15(() => { /* body not rendered: F7828 */ }, tmp2 - tmp);
    }
  } else {
    obj.sortIndex = sum1;
    const tmp30 = closure_6;
    let length = closure_6.length;
    closure_6.push(obj);
    if (0 < length) {
      while (true) {
        let tmp6 = length - 1 >>> 1;
        let tmp7 = tmp30[tmp6];
        let diff1 = tmp7.sortIndex - obj.sortIndex;
        let tmp9 = length;
        if (0 >= diff1) {
          diff1 = tmp7.id - obj.id;
        }
        if (0 >= diff1) {
          break;
        } else {
          tmp30[tmp6] = obj;
          tmp30[length] = tmp7;
          length = tmp6;
          if (0 >= tmp6) {
            break;
          }
        }
      }
    }
    const tmp10 = closure_12 || closure_11;
    if (!tmp10) {
      closure_12 = true;
      const tmp11 = closure_20;
      if (!tmp11) {
        closure_20 = true;
        closure_25();
      }
    }
  }
  return obj;

}
    const nativeRuntimeScheduler5 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler16 = globalThis.nativeRuntimeScheduler;
      unstable_scheduleCallback$1 = globalThis.nativeRuntimeScheduler.unstable_scheduleCallback;
    }
    function unstable_cancelCallback$1() { /* body not rendered: F2395 */ }
    const nativeRuntimeScheduler6 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler17 = globalThis.nativeRuntimeScheduler;
      unstable_cancelCallback$1 = globalThis.nativeRuntimeScheduler.unstable_cancelCallback;
    }
    function unstable_getCurrentPriorityLevel$1() {

  return closure_10;

}
    const nativeRuntimeScheduler7 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler18 = globalThis.nativeRuntimeScheduler;
      unstable_getCurrentPriorityLevel$1 = globalThis.nativeRuntimeScheduler.unstable_getCurrentPriorityLevel;
    }
    const nativeRuntimeScheduler8 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler19 = globalThis.nativeRuntimeScheduler;
      shouldYieldToHost = globalThis.nativeRuntimeScheduler.unstable_shouldYield;
    }
    function requestPaint() {

  closure_14 = true;

}
    const nativeRuntimeScheduler9 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler20 = globalThis.nativeRuntimeScheduler;
      requestPaint = globalThis.nativeRuntimeScheduler.unstable_requestPaint;
    }
    const nativeRuntimeScheduler10 = globalThis.nativeRuntimeScheduler;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler21 = globalThis.nativeRuntimeScheduler;
      getCurrentTime = globalThis.nativeRuntimeScheduler.unstable_now;
    }
    const nativeRuntimeScheduler11 = globalThis.nativeRuntimeScheduler;
    let num6 = 5;
    if (typeof globalThis.nativeRuntimeScheduler !== "undefined") {
      const nativeRuntimeScheduler22 = globalThis.nativeRuntimeScheduler;
      num6 = globalThis.nativeRuntimeScheduler.unstable_IdlePriority;
    }
    function throwNotImplemented() { /* body not rendered: F2401 */ }
    exports.unstable_IdlePriority = num6;
    exports.unstable_ImmediatePriority = num;
    exports.unstable_LowPriority = num5;
    exports.unstable_NormalPriority = num2;
    exports.unstable_Profiling = null;
    exports.unstable_UserBlockingPriority = num4;
    exports.unstable_cancelCallback = unstable_cancelCallback$1;
    exports.unstable_forceFrameRate = throwNotImplemented;
    exports.unstable_getCurrentPriorityLevel = unstable_getCurrentPriorityLevel$1;
    exports.unstable_next = throwNotImplemented;
    exports.unstable_now = getCurrentTime;
    exports.unstable_requestPaint = requestPaint;
    exports.unstable_runWithPriority = throwNotImplemented;
    exports.unstable_scheduleCallback = unstable_scheduleCallback$1;
    exports.unstable_shouldYield = shouldYieldToHost;
    exports.unstable_wrapCallback = throwNotImplemented;
  }
  closure_4 = Date;
  closure_5 = Date.now();
  getCurrentTime = function getCurrentTime() {

  return closure_4.now() - closure_5;

};
  closure_2 = getCurrentTime;
}
