module.exports = function f836(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _reactnative() {

  let tmp;
  let tmp2;
  try {
    tmp = closure_0;
    tmp2 = closure_1;
  } catch (e) {
    const tmpResult = tmp(tmp2[1]);
    closure_129_0 = tmpResult;
    closure_3 = function _reactnative() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_6 = function MaskedView() {
  var arg0;

  const children = arg0.children;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0 }));
  const tmp3 = closure_5;
  if (tmp3) {
    if (closure_4) {
      const obj = {};
      const jsx = closure_2().jsx;
      HermesBuiltin.arraySpread(obj, arraySpreadResult);
      obj.children = children;
      return jsx(tmp4, obj);
    }
  }
  return children;

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "MaskedView", obj);
  closure_4 = require(835, "@react-native-masked-view/masked-view").default;
  const UIManager = closure_3().UIManager;
  closure_5 = UIManager.getViewManagerConfig("RNCMaskedView") != null;
}
