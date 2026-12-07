module.exports = function f1068(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  let tmp2;
  const tmp = closure_0(closure_1[1]);
  if (!tmp) {
    const obj = { default: null };
    obj.default = tmp;
    tmp2 = obj;
  } else {
    tmp2 = tmp;
  }
  closure_129_0 = tmp2;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp2;

};
  closure_4 = function NoSSR() {
  var arg0;

  let tmp2;
  closure_129_0 = undefined;
  const children = arg0.children;
  const _default = closure_3().default;
  const state = _default.useState(false);
  [tmp2, ] = state;
  const _default2 = closure_3().default;
  const effect = _default2.useEffect(() => {

  closure_0(true);

}, []);
  if (tmp2) {
    const obj = { children: null };
    obj.children = children;
    return closure_2().jsx(closure_2().Fragment, obj);
  } else {
    return null;
  }

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "NoSSR", obj);
}
