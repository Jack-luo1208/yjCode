module.exports = function f816(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function Background() {
  var arg0;

  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0 }));
  const colors = closure_4.useTheme().colors;
  const jsx = closure_2().jsx;
  const obj = {};
  const View = closure_3().Animated.View;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  const items = [, ];
  const obj1 = { flex: 1, backgroundColor: colors.background };
  items[0] = obj1;
  items[1] = style;
  obj.style = items;
  return jsx(View, obj);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "Background", obj);
  closure_4 = require(633);
}
