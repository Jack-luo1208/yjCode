function beginEvent(arg0, arg1) {
  let nativeTraceIsTracingResult;
  const obj = closure_1_0;
  if (closure_1_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  if (nativeTraceIsTracingResult) {
    let tmp5 = arg0;
    if (typeof arg0 === "function") {
      tmp5 = arg0();
    }
    const result = obj.nativeTraceBeginSection(closure_1_1, tmp5, arg1);
  }
}
