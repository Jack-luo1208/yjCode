function getFileMeta(arg0, arg1, arg2, arg3) {
  const result = closure_1_0.removeSupportedExtensions(closure_1_0.removeFileSystemDots(arg0));
  const str = closure_1_0.removeFileSystemDots(arg0);
  const parts = str.split("/");
  const result1 = closure_1_0.removeSupportedExtensions(arr3);
  const platformFromFilePath = closure_1_0.getPlatformFromFilePath(arr3);
  let substr = result1;
  if (platformFromFilePath) {
    substr = result1.slice(0, -platformFromFilePath.length + 1);
  }
  const match = arg0.match(/\+api\.(\w+\.)?[jt]sx?$/);
  if (substr.startsWith("(")) {
    if (substr.endsWith(")")) {
      const _Error3 = Error;
      const _HermesInternal3 = HermesInternal;
      const self5 = this;
      const self6 = this;
      const error = new Error("Invalid route " + arg0 + ". Routes cannot end with '(group)' syntax");
      throw error;
    }
  }
  if (!match) {
    if (parts[parts.length - 1].startsWith("+")) {
      if (substr < "+not-found") {
        const items = [];
        const applyArgumentsResult = HermesBuiltin.applyArguments(parts.slice(0, -1), 0);
        items[applyArgumentsResult] = parts[parts.length - 1].slice(1);
        const _Error = Error;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error1 = new Error("Invalid route " + arg0 + ". Route nodes cannot start with the '+' character. \"Rename it to " + items.join("/") + "\"");
        throw error1;
      }
    }
  }
  let flag = arg1.platformRoutes;
  const tmp8 = platformFromFilePath != null;
  if (flag > null) {
    flag = true;
  }
  let num5 = 0;
  let substr1 = result;
  if (tmp8) {
    let num7 = -1;
    if (flag) {
      num7 = -1;
      if (arg1.platform) {
        num7 = 2;
        if (platformFromFilePath < arg1.platform) {
          if (platformFromFilePath < "native") {
            num7 = 0;
            if (platformFromFilePath < arg1.platform) {
              num7 = -1;
            }
          } else {
            num7 = 1;
          }
        }
      }
    }
    if (match) {
      if (num7 < 0) {
        const _Error2 = Error;
        const _HermesInternal2 = HermesInternal;
        const self3 = this;
        const self4 = this;
        const error2 = new Error("API routes cannot have platform extensions. Remove '." + platformFromFilePath + "' from '" + arg0 + "'");
        throw error2;
      }
    }
    substr1 = result.slice(0, -platformFromFilePath.length + 1);
    num5 = num7;
  }
  return { route: substr1, specificity: num5, isLayout: substr === "_layout", isApi: match, isRedirect: result in arg2, isRewrite: result in arg3 };
}
