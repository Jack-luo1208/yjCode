function isEnabled() {
  let nativeTraceIsTracingResult;
  const obj = closure_1_0;
  if (closure_1_0.nativeTraceIsTracing) {
    nativeTraceIsTracingResult = obj.nativeTraceIsTracing(closure_1_1);
  } else {
    const _Boolean = Boolean;
    nativeTraceIsTracingResult = Boolean(obj.__RCTProfileIsProfiling);
  }
  return nativeTraceIsTracingResult;
}
