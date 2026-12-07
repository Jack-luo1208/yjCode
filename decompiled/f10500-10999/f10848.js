function listener(arg0) {
  let tmp3;
  const current = closure_1_0.current;
  const result = closure_2_11.extractExpoPathFromURL(closure_1_1, arg0);
  let combined = result;
  if (!result.startsWith("/")) {
    const _HermesInternal = HermesInternal;
    combined = "/" + result;
  }
  if (current) {
    tmp3 = closure_1_9(arg0);
  }
  if (current) {
    if (tmp3) {
      closure_129_0 = current.getRootState();
      const routes = tmp3.routes;
      if (!routes.some(function() { /* body not rendered: F11171 */ })) {
        const action = { type: "NAVIGATE_TO_HREF", payload: null };
        const obj1 = { href: null, originalHref: null, options: null };
        obj1.href = combined;
        obj1.originalHref = arg0;
        obj1.options = { event: "NAVIGATE", __internal__popToNavigator: true };
        action.payload = obj1;
        closure_1_8(action);
      }
    }
  }
}
