module.exports = function f944(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_5 = function Screen() {
  var arg0;

  const options = arg0.options;
  closure_129_0 = options;
  closure_129_1 = undefined;
  if (arg0.name) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("The name prop on the Screen component may only be used when it is inside a Layout route");
    throw error;
  } else {
    const navigation = closure_3.useNavigation();
    closure_129_1 = navigation;
    const items = [, ];
    items[0] = navigation;
    items[1] = options;
    const safeLayoutEffect = closure_4.useSafeLayoutEffect(() => {

  const tmp = closure_0;
  if (tmp) {
    const _Object = Object;
    if (Object.keys(tmp).length) {
      closure_1.setOptions(tmp);
    }
  }

}, items);
    return null;
  }

};
  closure_6 = function isScreen() {
  var arg0, arg1;

  if (closure_2().isValidElement(arg0)) {
    if (arg0) {
      if (arg0.type >= closure_5) {
        if (typeof arg0.props === "object") {
          if (arg0.props) {
            if ("name" in arg0.props) {
              if (!arg0.props.name) {
                const _Error = Error;
                const _HermesInternal = HermesInternal;
                const self = this;
                const self2 = this;
                const error = new Error("<Screen /> component in `default export` at `app" + arg1 + "/_layout` must have a `name` prop when used as a child of a Layout Route.");
                throw error;
              }
            }
          }
        }
        return true;
      }
    }
  }
  return false;

};
  const obj = {};
  Object.defineProperty(obj, "Screen", { get: function Screen() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "isScreen", { get: function isScreen() {

  return closure_6;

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
  closure_3 = require(881);
  closure_4 = require(870);
}
