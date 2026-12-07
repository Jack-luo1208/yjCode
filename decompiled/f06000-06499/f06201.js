function useAwaitedScreensIcon(arg0) {
  let tmp4;
  closure_129_0 = arg0;
  let src;
  if (arg0) {
    if (typeof arg0 === "object") {
      if ("src" in arg0) {
        src = arg0.src;
      }
    }
  }
  closure_129_1 = src;
  let renderingMode;
  if (arg0) {
    if (typeof arg0 === "object") {
      if ("renderingMode" in arg0) {
        renderingMode = arg0.renderingMode;
      }
    }
  }
  closure_129_2 = renderingMode;
  const state = closure_1_2().useState(undefined);
  [tmp4, ] = state;
  const items = [];
  items[0] = src;
  const effect = closure_1_2().useEffect(function() { /* body not rendered: F9248 */ }, items);
  const items1 = [, , ];
  items1[0] = tmp4;
  items1[1] = arg0;
  items1[2] = renderingMode;
  return closure_1_2().useMemo(() => { /* body not rendered: F9249 */ }, items1);
}
