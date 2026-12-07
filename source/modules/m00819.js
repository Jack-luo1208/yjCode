module.exports = function f821(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactnative() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_8 = function useLinkToPathProps() {
  var arg0;

  const href = arg0.href;
  closure_0 = href;
  closure_1 = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0 }));
  closure_2 = undefined;
  closure_2 = closure_5.useRouterActions();
  let appendBaseUrlResult = href;
  if (!closure_7.shouldLinkExternally(href)) {
    const appendBaseUrl = closure_4.appendBaseUrl;
    const tmp5 = closure_6.stripGroupSegmentsFromPath(href) || "/";
    appendBaseUrlResult = appendBaseUrl(tmp5);
  }
  return { href: appendBaseUrlResult, role: "link", onPress() { /* body not rendered: F9059 */ } };

};
  closure_9 = function shouldHandleMouseEvent() {
  var arg0;

  if (closure_2().Platform.OS < "web") {
    let defaultPrevented;
    if (arg0 != null) {
      defaultPrevented = arg0.defaultPrevented;
    }
    return !defaultPrevented;
  } else {
    if (arg0) {
      let defaultPrevented1;
      if (arg0 != null) {
        defaultPrevented1 = arg0.defaultPrevented;
      }
      let flag = false;
      if (!defaultPrevented1) {
        flag = false;
        if ("button" in arg0) {
          flag = false;
          if (!arg0.metaKey) {
            flag = false;
            if (!arg0.altKey) {
              flag = false;
              if (!arg0.ctrlKey) {
                flag = false;
                if (!arg0.shiftKey) {
                  if (arg0.button > null) {
                    const items = [, , , ];
                    items[0] = undefined;
                    items[1] = null;
                    items[2] = "";
                    items[3] = "self";
                    flag = false;
                    if (items.includes(arg0.currentTarget.target)) {
                      flag = true;
                    }
                  } else {
                    flag = false;
                  }
                }
              }
            }
          }
        }
      }
      if (flag) {
        arg0.preventDefault();
        return true;
      }
    }
    return false;
  }

};
  const obj = {};
  Object.defineProperty(obj, "default", { get: function default_() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "shouldHandleMouseEvent", { get: function shouldHandleMouseEvent() {

  return closure_9;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp2 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  closure_3 = require(704);
  closure_4 = require(666);
  closure_5 = require(820);
  closure_6 = require(613);
  closure_7 = require(672);
}
