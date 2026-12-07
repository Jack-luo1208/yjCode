function LinkZoomTransitionAlignmentRectDetector(arg0) {
  if (closure_1_9) {
    const obj = {};
    const jsx = closure_1_2().jsx;
    HermesBuiltin.arraySpread(obj, arg0);
    obj.disableForceFlatten = true;
    obj.collapsable = false;
    obj.collapsableChildren = false;
    obj.style = { display: "contents" };
    return jsx(tmp2, obj);
  } else {
    return null;
  }
}
