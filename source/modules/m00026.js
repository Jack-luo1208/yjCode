module.exports = function f28(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  function isEnabled() {

  let nativeTraceIsTracingResult;
  const obj = closure_0;
  if (closure_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  return nativeTraceIsTracingResult;

}
  closure_3 = isEnabled;
  exports.isEnabled = isEnabled;
  exports.setEnabled = function setEnabled() { /* body not rendered: F1453 */ };
  exports.beginEvent = function beginEvent() {
  var arg0, arg1;

  let nativeTraceIsTracingResult;
  const obj = closure_0;
  if (closure_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  if (nativeTraceIsTracingResult) {
    let tmp5 = arg0;
    if (typeof arg0 === "function") {
      tmp5 = arg0();
    }
    const result = obj.nativeTraceBeginSection(closure_1, tmp5, arg1);
  }

};
  exports.endEvent = function endEvent() {
  var arg0;

  let nativeTraceIsTracingResult;
  let obj;
  try {
    obj = closure_0;
    if (closure_0.nativeTraceIsTracing) {
      nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1);
    }
    if (nativeTraceIsTracingResult) {
      const result = obj.nativeTraceEndSection(closure_1, arg0);
    }
  } catch (e) {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }

};
  exports.trace = function trace() {
  var arg0, arg1, arg2;

  if (closure_3()) {
    let tmp2 = arg0;
    if (typeof arg0 === "function") {
      tmp2 = arg0();
    }
    const result = closure_0.nativeTraceBeginSection(closure_1, tmp2, arg2);
    const tmp7 = arg1();
    const result1 = closure_0.nativeTraceEndSection(closure_1);
    return tmp7;
  } else {
    return arg1();
  }

};
  exports.beginAsyncEvent = function beginAsyncEvent() {
  var arg0, arg1;

  let nativeTraceIsTracingResult;
  const tmp = closure_2;
  const obj = closure_0;
  if (closure_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  if (nativeTraceIsTracingResult) {
    closure_2 = closure_2 + 1;
    let tmp7 = arg0;
    if (typeof arg0 === "function") {
      tmp7 = arg0();
    }
    const result = obj.nativeTraceBeginAsyncSection(closure_1, tmp7, tmp, arg1);
  }
  return tmp;

};
  exports.endAsyncEvent = function endAsyncEvent() {
  var arg0, arg1, arg2;

  let nativeTraceIsTracingResult;
  const obj = closure_0;
  if (closure_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  if (nativeTraceIsTracingResult) {
    let tmp5 = arg0;
    if (typeof arg0 === "function") {
      tmp5 = arg0();
    }
    const result = obj.nativeTraceEndAsyncSection(closure_1, tmp5, arg1, arg2);
  }

};
  exports.counterEvent = function counterEvent() {
  var arg0, arg1;

  let nativeTraceIsTracingResult;
  const obj = closure_0;
  if (closure_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  if (nativeTraceIsTracingResult) {
    let tmp5 = arg0;
    if (typeof arg0 === "function") {
      tmp5 = arg0();
    }
    if (obj.nativeTraceCounter) {
      obj.nativeTraceCounter(closure_1, tmp5, arg1);
    }
  }

};
  closure_1 = 8192;
  closure_2 = 0;
}
