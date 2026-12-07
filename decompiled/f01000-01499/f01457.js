function beginAsyncEvent(arg0, arg1) {
  let nativeTraceIsTracingResult;
  const tmp = closure_1_2;
  const obj = closure_1_0;
  if (closure_1_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  if (nativeTraceIsTracingResult) {
    closure_1_2 = closure_1_2 + 1;
    let tmp7 = arg0;
    if (typeof arg0 === "function") {
      tmp7 = arg0();
    }
    const result = obj.nativeTraceBeginAsyncSection(closure_1_1, tmp7, tmp, arg1);
  }
  return tmp;
}
