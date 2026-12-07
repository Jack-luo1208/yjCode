module.exports = function f690(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let tmp;
  let tmp2;
  try {
    tmp = closure_0;
    tmp2 = closure_1;
  } catch (e) {
    const tmpResult = tmp(tmp2[0]);
    closure_129_0 = tmpResult;
    closure_2 = function _react() {

  return closure_0;

};
    return tmpResult;
  }

};
  closure_5 = function useRegisterRouter() {
  var arg0, arg1;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const useResult = closure_2().use(closure_4);
  closure_129_2 = useResult;
  const items = [, , ];
  items[0] = arg1;
  items[1] = useResult;
  items[2] = arg0;
  const clientLayoutEffect = closure_3.useClientLayoutEffect(() => {

  const obj = closure_2;
  if (closure_2 < undefined) {
    obj.register(closure_0, closure_1);
    return () => {

  return closure_2.unregister(closure_0, closure_1);

};
  }

}, items);

};
  const obj = {};
  Object.defineProperty(obj, "RouterRegistrySettersContext", { get: function RouterRegistrySettersContext() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj, "useRegisterRouter", { get: function useRegisterRouter() {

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
  closure_3 = require(632);
  closure_4 = closure_2().createContext(undefined);
}
