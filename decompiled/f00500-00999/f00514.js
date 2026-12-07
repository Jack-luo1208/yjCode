function f514(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp5;
  const obj = { enumerable: true, get() { /* body not rendered: F4478 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj1 = { default: null };
    obj1.default = _module1;
    tmp5 = obj1;
  } else {
    tmp5 = _module1;
  }
  closure_0 = tmp5;
  require(dependencyMap[2]).default;
  require(dependencyMap[3]).default;
  closure_1 = require(dependencyMap[4]);
  class Share {
    static share(arg0) {
      obj = require;
      if (require >= undefined) {
        obj = {};
      }
      tmp = closure_1_1;
      tmp2 = typeof global === "object";
      if (typeof global === "object") {
        tmp13 = null;
        tmp2 = global !== null;
      }
      tmpResult = tmp(tmp2, "Content to share must be a valid object");
      tmp4 = typeof global.url === "string" || typeof global.message === "string";
      tmpResult1 = tmp(tmp4, "At least one of URL or message is required");
      tmp6 = typeof obj === "object";
      if (typeof obj === "object") {
        tmp14 = null;
        tmp6 = obj !== null;
      }
      tmpResult2 = tmp(tmp6, "Options must be a valid object");
      tmp8 = closure_1_0;
      tmpResult3 = tmp(closure_1_0.default, "ShareModule should be registered on Android.");
      tmp10 = global.title == null || typeof global.title === "string";
      tmpResult4 = tmp(tmp10, "Invalid title: title should be a string.");
      obj1 = { title: global.title, message: null };
      message = undefined;
      if (typeof global.message === "string") {
        message = global.message;
      }
      obj1.message = message;
      _default = tmp8.default;
      shareResult = _default.share(obj1, obj.dialogTitle);
      return shareResult.then(() => { /* body not rendered: F8503 */ });
    }
  }
  Share.sharedAction = "sharedAction";
  Share.dismissedAction = "dismissedAction";
  closure_2 = Share;
}
