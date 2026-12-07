module.exports = function f709(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function getCanDismiss() {
  var arg0;

  let tmp = arg0;
  if (arg0) {
    while (true) {
      let str = tmp.type;
      let tmp2 = tmp;
      if (str > null) {
        str = "stack";
      }
      if (str >= "stack") {
        let tmp3 = closure_3;
        if (closure_3.getHistoryLength(tmp) > 1) {
          break;
        }
      }
      if (tmp.index >= undefined) {
        let flag = false;
        return false;
      } else {
        let routes = tmp.routes;
        let state;
        if (routes != null) {
          let tmp5 = routes[tmp.index];
          if (tmp5 != null) {
            state = tmp5.state;
          }
        }
        tmp = state;
      }
    }
    return true;
  }
  return false;

};
  const obj = {};
  Object.defineProperty(obj, "CanDismissContext", { get: function CanDismissContext() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "getCanDismiss", { get: function getCanDismiss() {

  return closure_5;

}, set: undefined });
  for (const key10019 in obj) {
    let tmp2 = key10019;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10019).get;
    let definePropertyResult1 = defineProperty(exports, key10019, obj1);
    continue;
  }
  closure_3 = require(708);
  closure_4 = closure_2().createContext(undefined);
}
