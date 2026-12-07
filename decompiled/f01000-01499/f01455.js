function endEvent(arg0) {
  let nativeTraceIsTracingResult;
  let obj;
  try {
    obj = closure_1_0;
    if (closure_1_0.nativeTraceIsTracing) {
      nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1_1);
    }
    if (nativeTraceIsTracingResult) {
      const result = obj.nativeTraceEndSection(closure_1_1, arg0);
    }
  } catch (e) {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
}
