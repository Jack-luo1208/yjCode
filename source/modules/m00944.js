module.exports = function f946(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function useStandardEmitter() {
  var arg0;

  closure_129_0 = arg0;
  const items = [];
  items[0] = arg0;
  return closure_2().useMemo(() => {

  return { emit() {
  var arg0;

  const emitResult = closure_0.emit(arg0);
  closure_129_0 = emitResult;
  const obj = { type: arg0.type, data: arg0.data, target: arg0.target };
  if ("defaultPrevented" in emitResult) {
    const _Object = Object;
    const obj1 = { defaultPrevented: null, preventDefault: null };
    const obj5 = { enumerable: true, get: null };
    obj5.get = function get() {

  return closure_0.defaultPrevented;

};
    obj1.defaultPrevented = obj5;
    const obj6 = { enumerable: true, value: null };
    obj6.value = emitResult.preventDefault;
    obj1.preventDefault = obj6;
    return Object.defineProperties(obj, obj1);
  } else {
    return obj;
  }

} };

}, items);

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "useStandardEmitter", obj);
}
