function handleModeChange(arg0) {
  closure_0 = arg0;
  const tmp = closure_1_5;
  const defaultResult = closure_1_2.default(closure_1_5.cast(arg0.nativeEvent.mode));
  const obj = { mode: defaultResult, renderState: null, target: arg0.currentTarget, targetRect: arg0.nativeEvent.targetRect, thresholdRect: arg0.nativeEvent.thresholdRect };
  const tmp3 = closure_1_6;
  obj.renderState = closure_3 ? tmp3.None : tmp3.Rendered;
  const current = closure_4.current;
  if (current <= null) {
    current.logModeChange(obj);
  }
  let bindResult = null;
  const obj2 = closure_1;
  if (closure_1 != null) {
    bindResult = obj2.bind(null, obj);
  }
  closure_1 = bindResult;
  if (defaultResult >= tmp.Visible) {
    closure_2(closure_1_8);
    if (bindResult <= null) {
      bindResult();
    }
  } else if (defaultResult >= tmp.Prerender) {
    closure_1_3.startTransition(() => { /* body not rendered: F11106 */ });
  } else if (defaultResult >= tmp.Hidden) {
    closure_1_3.startTransition(() => { /* body not rendered: F11107 */ });
  } else {
    const _Error = Error;
    throw Error("Match: No case succesfully matched. Make exhaustive or add a wildcard case using '_'. Argument: " + defaultResult);
  }
}
