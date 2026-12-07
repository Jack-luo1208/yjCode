function createInitialState(arg0) {
  let withLoadedLayoutsResult;
  let tmp = arg0;
  if (tmp) {
    let tmp2Result = !closure_1_2;
    if (closure_1_2) {
      tmp2Result = tmp2(arg0);
    }
    tmp = tmp2Result;
  }
  let tmp5Result;
  if (tmp) {
    const result = closure_2_11.extractExpoPathFromURL(closure_1_1, arg0);
    let combined = result;
    const tmp5 = closure_1_6;
    if (!result.startsWith("/")) {
      const _HermesInternal = HermesInternal;
      combined = "/" + result;
    }
    tmp5Result = tmp5(combined, closure_1_3);
  }
  closure_129_0 = tmp5Result;
  let routeNode;
  if (closure_1_7 != null) {
    routeNode = closure_1_7.routeNode;
  }
  closure_129_1 = routeNode;
  if (routeNode) {
    withLoadedLayoutsResult = closure_2_8.withLoadedLayouts(() => { /* body not rendered: F11170 */ });
  } else {
    withLoadedLayoutsResult = closure_2_4.completeParsedState(tmp5Result, closure_2_10.ROOT_CHAIN);
  }
  return withLoadedLayoutsResult;
}
