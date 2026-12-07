function useRenderDebugInfo(arg0) {
  closure_0 = arg0;
  const _default = closure_0.default;
  const ref = _default.useRef(null);
  closure_1 = ref;
  const _default2 = closure_0.default;
  const ref1 = _default2.useRef(-1);
  closure_2 = ref1;
  const _default3 = closure_0.default;
  closure_3 = _default3.useEffectEvent(function() { /* body not rendered: F9033 */ });
  const _default4 = closure_0.default;
  const effect = _default4.useEffect(() => { /* body not rendered: F9034 */ }, []);
  const RNSLog = closure_2.RNSLog;
  RNSLog.log("" + arg0 + " [" + ref1.current + "] " + "rendered");
  return ref;
}
