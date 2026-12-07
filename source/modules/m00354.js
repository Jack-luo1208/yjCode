module.exports = function f356(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_1 = function useRefEffect() {
  var arg0;

  closure_129_0 = arg0;
  closure_129_1 = closure_0.useRef(undefined);
  const items = [];
  items[0] = arg0;
  return closure_0.useCallback(function() {
  var arg0;

  const obj = closure_1;
  if (closure_1.current) {
    obj.current();
    obj.current = undefined;
  }
  if (arg0 <= null) {
    obj.current = closure_0(arg0);
  }

}, items);

};
    const _Object = Object;
  } catch (e) {
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(50);
  }
}
