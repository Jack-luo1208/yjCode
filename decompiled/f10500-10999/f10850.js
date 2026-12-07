function f10850(arg0) {
  const applyRedirectsResult = closure_2_5.applyRedirects(arg0, closure_1_1);
  if (applyRedirectsResult) {
    const obj = closure_1_4;
    let redirectSystemPath;
    if (obj != null) {
      redirectSystemPath = obj.redirectSystemPath;
    }
    if (typeof redirectSystemPath === "function") {
      const obj1 = { path: null, initial: true };
      obj1.path = applyRedirectsResult;
      return obj.redirectSystemPath(obj1);
    }
  }
  return applyRedirectsResult;
}
