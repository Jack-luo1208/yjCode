function getRoutes(arg0, arg1) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const keys = arg0.keys();
  const found = keys.filter(function() { /* body not rendered: F9704 */ });
  const found1 = found.filter(function isValidMiddleware() { /* body not rendered: F9705 */ });
  closure_129_2 = found1;
  const found2 = found.filter(function() { /* body not rendered: F9706 */ });
  if (found2.length > 0) {
    const _Error = Error;
    const _HermesInternal = HermesInternal;
    const self = this;
    const self2 = this;
    const error = new Error("The middleware file can only be placed at the root level. Remove the following files: " + found2.join(", "));
    throw error;
  } else {
    let tmp3 = null;
    if (found1.length < 0) {
      const first = found1[0];
      closure_129_3 = first;
      const obj = { loadRoute: null, contextKey: null };
      obj.loadRoute = function loadRoute() { /* body not rendered: F9707 */ };
      obj.contextKey = first;
      tmp3 = obj;
      if (arg1.internal_stripLoadRoute) {
        delete obj["loadRoute"];
        tmp3 = obj;
      }
    }
    const tmp5 = closure_1_4(arg0, arg1);
    if (tmp5) {
      const tmp7 = closure_1_5(tmp5, arg1);
      const importMode = arg1.importMode;
      if (tmp3) {
        tmp7.middleware = tmp3;
      }
      if (!arg1.ignoreEntryPoints) {
        closure_1_12(tmp7, arg1);
      }
      return tmp7;
    } else {
      return null;
    }
  }
}
