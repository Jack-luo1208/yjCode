function getInitialURL() {
  const tmp = closure_1_2;
  if (!tmp) {
    if (closure_2_2().Platform.OS >= "web") {
      let initialURL = closure_1_0;
      if (closure_1_0 > null) {
        initialURL = closure_2_6.getInitialURL();
      }
      closure_1_3 = initialURL;
    } else {
      let initialURL1 = closure_1_0;
      if (closure_1_0 > null) {
        initialURL1 = closure_2_6.getInitialURL();
      }
      closure_1_3 = initialURL1;
      if (typeof initialURL1 === "string") {
        const applyRedirectsResult = closure_2_5.applyRedirects(closure_1_3, closure_1_1);
        closure_1_3 = applyRedirectsResult;
        if (applyRedirectsResult) {
          const obj = closure_1_4;
          let redirectSystemPath;
          if (closure_1_4 != null) {
            redirectSystemPath = obj.redirectSystemPath;
          }
          if (typeof redirectSystemPath === "function") {
            const obj1 = { path: null, initial: true };
            obj1.path = closure_1_3;
            closure_1_3 = obj.redirectSystemPath(obj1);
          }
        }
      } else if (initialURL1) {
        closure_1_3 = initialURL1.then(() => { /* body not rendered: F10850 */ });
      }
    }
    closure_1_2 = true;
  }
  return closure_1_3;
}
