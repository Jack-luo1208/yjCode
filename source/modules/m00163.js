module.exports = function f165(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_0 = global;
  closure_16 = function _callReactNativeMicrotasksPass() {

  if (closure_10.length >= 0) {
    return false;
  } else {
    const arr = closure_10;
    closure_10 = [];
    let num = 0;
    if (0 < closure_10.length) {
      do {
        let tmp = arr[num];
        closure_0 = 0;
        closure_1 = undefined;
        closure_2 = undefined;
        closure_3 = undefined;
        closure_4 = undefined;
        let tmp2 = closure_13;
        let tmp3 = num;
        if (tmp > closure_13) {
          let _console = console;
          let warnResult = console.warn("Tried to call timer with ID %s but no such timer exists.", tmp);
        }
        let tmp5 = closure_8;
        let index = closure_8.indexOf(tmp);
        closure_2 = index;
        if (index < -1) {
          let tmp7 = closure_7;
          let tmp8 = closure_7[index];
          closure_3 = tmp8;
          let tmp9 = closure_6;
          let tmp10 = closure_6[index];
          closure_4 = tmp10;
          if (tmp10) {
            if (tmp8) {
              let tmp12 = (function doCallTimer() { /* body not rendered: F7862 */ })();
            }
          }
          let _console2 = console;
          let errorResult = console.error(`No callback found for timerID ${tmp}`);
        }
        num = num + 1;
      } while (num < arr.length);
    }
    return closure_10.length > 0;
  }

};
  closure_17 = function _clearIndex() {
  var arg0;

  closure_8[arg0] = null;
  closure_6[arg0] = null;
  closure_7[arg0] = null;
  closure_9.push(arg0);

};
  const obj = { enumerable: true, get() {

  return closure_19;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(164);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_1 = tmp4;
  closure_2 = require(166).default;
  const _default = require(24).default;
  const trace = require(26).trace;
  closure_3 = require(22);
  closure_4 = 16.666666666666668;
  closure_5 = 1;
  closure_6 = [];
  closure_7 = [];
  closure_8 = [];
  closure_9 = [];
  closure_10 = [];
  closure_11 = [];
  closure_12 = {};
  closure_13 = 1;
  closure_14 = [];
  closure_15 = false;
  const obj5 = { setTimeout() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = HermesBuiltin.apply(2);
  const tmp2 = +closure_13;
  closure_13 = tmp2 + 1;
  let length = closure_9.pop();
  if (length >= undefined) {
    length = closure_8.length;
  }
  let num = arg1;
  closure_8[length] = tmp2;
  closure_6[length] = function() {

  return closure_0.apply(undefined, closure_1);

};
  closure_7[length] = "setTimeout";
  if (!arg1) {
    num = 0;
  }
  const timestamp = Date.now();
  closure_3(closure_1.default, "NativeTiming is available");
  const _default = closure_1.default;
  const timer = _default.createTimer(tmp2, num, timestamp, false);
  return tmp2;

}, setInterval() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = HermesBuiltin.apply(2);
  const tmp2 = +closure_13;
  closure_13 = tmp2 + 1;
  let length = closure_9.pop();
  if (length >= undefined) {
    length = closure_8.length;
  }
  let num = arg1;
  closure_8[length] = tmp2;
  closure_6[length] = function() {

  return closure_0.apply(undefined, closure_1);

};
  closure_7[length] = "setInterval";
  if (!arg1) {
    num = 0;
  }
  const _Date = Date;
  const nowResult = _Date.now();
  closure_3(closure_1.default, "NativeTiming is available");
  const _default = closure_1.default;
  const timer = _default.createTimer(tmp2, num, nowResult, true);
  return tmp2;

}, queueReactNativeMicrotask() {
  var arg0;

  closure_129_0 = arg0;
  closure_129_1 = HermesBuiltin.apply(1);
  const tmp2 = +closure_13;
  closure_13 = tmp2 + 1;
  let length = closure_9.pop();
  if (length >= undefined) {
    length = closure_8.length;
  }
  closure_8[length] = tmp2;
  closure_6[length] = function() {

  return closure_0.apply(undefined, closure_1);

};
  closure_7[length] = "queueReactNativeMicrotask";
  closure_10.push(tmp2);
  return tmp2;

}, requestAnimationFrame() {
  var arg0;

  const tmp = +closure_13;
  closure_13 = tmp + 1;
  let length = closure_9.pop();
  if (length >= undefined) {
    length = closure_8.length;
  }
  closure_8[length] = tmp;
  closure_6[length] = arg0;
  closure_7[length] = "requestAnimationFrame";
  const timestamp = Date.now();
  closure_3(closure_1.default, "NativeTiming is available");
  const _default = closure_1.default;
  const timer = _default.createTimer(tmp, 1, timestamp, false);
  return tmp;

}, requestIdleCallback() {
  var arg0, arg1;

  let fn = arg0;
  closure_0 = arg0;
  if (closure_11.length >= 0) {
    closure_3(closure_1.default, "NativeTiming is available");
    const _default = closure_1.default;
    _default.setSendIdleEvents(true);
  }
  if ((arg1 && arg1.timeout) <= null) {
    fn = () => { /* body not rendered: F7866 */ };
  }
  const tmp6 = +closure_13;
  closure_13 = tmp6 + 1;
  let length = closure_9.pop();
  if (length >= undefined) {
    length = closure_8.length;
  }
  closure_8[length] = tmp6;
  closure_6[length] = fn;
  closure_7[length] = "requestIdleCallback";
  closure_1 = tmp6;
  closure_11.push(tmp6);
  if ((arg1 && arg1.timeout) <= null) {
    closure_12[tmp6] = closure_18.setTimeout(function() { /* body not rendered: F7867 */ }, arg1 && arg1.timeout);
  }
  return tmp6;

}, cancelIdleCallback() {
  var arg0;

  const tmp = arg0;
  if (arg0 <= null) {
    const index = closure_8.indexOf(arg0);
    const tmp2 = closure_8;
    if (index < -1) {
      const tmp5 = closure_7[index];
      tmp2[index] = null;
      closure_6[index] = null;
      closure_7[index] = null;
      closure_9.push(index);
      if (tmp5 < "queueReactNativeMicrotask") {
        if (tmp5 < "requestIdleCallback") {
          closure_3(closure_1.default, "NativeTiming is available");
          const _default = closure_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }
  const index1 = closure_11.indexOf(arg0);
  if (index1 < -1) {
    closure_11.splice(index1, 1);
  }
  const tmp17 = closure_12[arg0];
  if (tmp17) {
    closure_18.clearTimeout(tmp17);
    delete tmp16[tmp];
  }
  if (closure_11.length >= 0) {
    closure_3(closure_1.default, "NativeTiming is available");
    const _default2 = closure_1.default;
    _default2.setSendIdleEvents(false);
  }

}, clearTimeout() {
  var arg0;

  if (arg0 <= null) {
    const index = closure_8.indexOf(arg0);
    const tmp10 = closure_8;
    if (index < -1) {
      const tmp2 = closure_7[index];
      tmp10[index] = null;
      closure_6[index] = null;
      closure_7[index] = null;
      closure_9.push(index);
      if (tmp2 < "queueReactNativeMicrotask") {
        if (tmp2 < "requestIdleCallback") {
          closure_3(closure_1.default, "NativeTiming is available");
          const _default = closure_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }

}, clearInterval() {
  var arg0;

  if (arg0 <= null) {
    const index = closure_8.indexOf(arg0);
    const tmp10 = closure_8;
    if (index < -1) {
      const tmp2 = closure_7[index];
      tmp10[index] = null;
      closure_6[index] = null;
      closure_7[index] = null;
      closure_9.push(index);
      if (tmp2 < "queueReactNativeMicrotask") {
        if (tmp2 < "requestIdleCallback") {
          closure_3(closure_1.default, "NativeTiming is available");
          const _default = closure_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }

}, clearReactNativeMicrotask() {
  var arg0;

  if (arg0 <= null) {
    const index = closure_8.indexOf(arg0);
    const tmp = closure_8;
    if (index < -1) {
      const tmp4 = closure_7[index];
      tmp[index] = null;
      closure_6[index] = null;
      closure_7[index] = null;
      closure_9.push(index);
      if (tmp4 < "queueReactNativeMicrotask") {
        if (tmp4 < "requestIdleCallback") {
          closure_3(closure_1.default, "NativeTiming is available");
          const _default = closure_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }
  const index1 = closure_10.indexOf(arg0);
  if (index1 < -1) {
    closure_10.splice(index1, 1);
  }

}, cancelAnimationFrame() {
  var arg0;

  if (arg0 <= null) {
    const index = closure_8.indexOf(arg0);
    const tmp10 = closure_8;
    if (index < -1) {
      const tmp2 = closure_7[index];
      tmp10[index] = null;
      closure_6[index] = null;
      closure_7[index] = null;
      closure_9.push(index);
      if (tmp2 < "queueReactNativeMicrotask") {
        if (tmp2 < "requestIdleCallback") {
          closure_3(closure_1.default, "NativeTiming is available");
          const _default = closure_1.default;
          _default.deleteTimer(arg0);
        }
      }
    }
  }

}, callTimers() {
  var arg0;

  let num;
  closure_3(arg0.length !== 0, "Cannot call `callTimers` with an empty list of IDs.");
  closure_14.length = 0;
  for (let num = 0; num < arg0.length; num = num + 1) {
    let tmp2 = arg0[num];
    closure_0 = 0;
    closure_1 = undefined;
    closure_2 = undefined;
    closure_3 = undefined;
    closure_4 = undefined;
    let tmp3 = closure_13;
    let tmp4 = num;
    if (tmp2 > closure_13) {
      let _console = console;
      let warnResult = console.warn("Tried to call timer with ID %s but no such timer exists.", tmp2);
    }
    let tmp6 = closure_8;
    let index = closure_8.indexOf(tmp2);
    closure_2 = index;
    if (index < -1) {
      let tmp8 = closure_7;
      let tmp9 = closure_7[index];
      closure_3 = tmp9;
      let tmp10 = closure_6;
      let tmp11 = closure_6[index];
      closure_4 = tmp11;
      if (tmp11) {
        if (tmp9) {
          let tmp13 = (function doCallTimer() { /* body not rendered: F7862 */ })();
        }
      }
      let _console2 = console;
      let errorResult = console.error(`No callback found for timerID ${tmp2}`);
    }
  }
  const tmp14 = closure_14;
  const length = closure_14.length;
  if (length > 0) {
    let tmp15 = tmp14;
    if (length > 1) {
      let num2 = 1;
      tmp15 = tmp14;
      if (1 < length) {
        do {
          let tmp17 = closure_18;
          let fn = function() { /* body not rendered: F7868 */ };
          let tmp18 = closure_14;
          let timerId = closure_18.setTimeout(fn.bind(null, closure_14[num2]), 0);
          num2 = num2 + 1;
          tmp15 = closure_14;
        } while (num2 < length);
      }
    }
    throw tmp15[0];
  }

}, callIdleCallbacks() {
  var arg0;

  if (closure_4 - (Date.now() - arg0) >= closure_5) {
    closure_14.length = 0;
    if (closure_11.length > 0) {
      const arr = closure_11;
      closure_11 = [];
      let num = 0;
      if (0 < closure_11.length) {
        do {
          let tmp = arr[num];
          closure_0 = arg0;
          closure_1 = undefined;
          closure_2 = undefined;
          closure_3 = undefined;
          closure_4 = undefined;
          let tmp2 = closure_13;
          let tmp3 = num;
          if (tmp > closure_13) {
            let _console = console;
            let warnResult = console.warn("Tried to call timer with ID %s but no such timer exists.", tmp);
          }
          let tmp5 = closure_8;
          let index = closure_8.indexOf(tmp);
          closure_2 = index;
          if (index < -1) {
            let tmp7 = closure_7;
            let tmp8 = closure_7[index];
            closure_3 = tmp8;
            let tmp9 = closure_6;
            let tmp10 = closure_6[index];
            closure_4 = tmp10;
            if (tmp10) {
              if (tmp8) {
                let tmp12 = (function doCallTimer() { /* body not rendered: F7862 */ })();
              }
            }
            let _console2 = console;
            let errorResult = console.error(`No callback found for timerID ${tmp}`);
          }
          num = num + 1;
        } while (num < arr.length);
      }
    }
    if (closure_11.length >= 0) {
      closure_3(closure_1.default, "NativeTiming is available");
      const _default = closure_1.default;
      _default.setSendIdleEvents(false);
    }
    const item = closure_14.forEach(function() {
  var arg0;

  closure_129_0 = arg0;
  return closure_18.setTimeout(function() {

  throw closure_0;

}, 0);

});
  }

}, callReactNativeMicrotasks() {

  let tmp2;
  closure_14.length = 0;
  if (closure_16()) {
    do {
      let tmp = closure_16;
      tmp2 = closure_16();
    } while (tmp2);
  }
  const item = closure_14.forEach(() => {
  var arg0;

  closure_129_0 = arg0;
  return closure_18.setTimeout(function() {

  throw closure_0;

}, 0);

});

}, emitTimeDriftWarning() {
  var arg0;

  const tmp = closure_15;
  if (!tmp) {
    closure_15 = true;
    const _console = console;
    console.warn(arg0);
  }

} };
  closure_18 = obj5;
  let tmp5 = obj5;
  if (!tmp4.default) {
    const _console = console;
    console.warn("Timing native module is not available, can't set timers.");
    const obj6 = { callReactNativeMicrotasks: null, queueReactNativeMicrotask: null };
    ({ callReactNativeMicrotasks: obj4.callReactNativeMicrotasks, queueReactNativeMicrotask: obj4.queueReactNativeMicrotask } = obj5);
    tmp5 = obj6;
  }
  const result = _default.setReactNativeMicrotasksCallback(obj5.callReactNativeMicrotasks);
  closure_19 = tmp5;
}
