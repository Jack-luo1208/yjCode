module.exports = function f1038(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let definePropertyResult2;
  let obj7;
  function composeRefs() { /* body not rendered: F6894 */ }
  closure_5 = composeRefs;
  function useComposedRefs() {

  const applyResult = HermesBuiltin.apply(0);
  const items = [];
  const useCallback = closure_4.useCallback;
  HermesBuiltin.applyArguments(applyResult, 0);
  return useCallback(HermesBuiltin.applyWithNewTarget(items, undefined), applyResult);

}
  closure_6 = useComposedRefs;
  closure_0 = defineProperty;
  closure_1 = Object.getOwnPropertyDescriptor;
  closure_2 = Object.getOwnPropertyNames;
  closure_3 = Object.prototype.hasOwnProperty;
  const obj = {};
  const obj1 = { composeRefs() {

  return closure_5;

}, useComposedRefs() {

  return closure_6;

} };
  for (const key10023 in obj1) {
    let tmp9 = key10023;
    let obj6 = { get: null, enumerable: true };
    obj6.get = obj1[key10023];
    let definePropertyResult = defineProperty(obj, key10023, obj6);
    continue;
  }
  function __copyProps() {
  var arg0, arg1, arg2, arg3;

  closure_0 = arg0;
  closure_1 = arg1;
  if (!arg1) {
    return arg0;
  }
  function _loop() { /* body not rendered: F9610 */ }
  const tmp = closure_2(arg1);
  const iter = tmp[Symbol.iterator]();
  while (iter < undefined) {
    let _loopResult = _loop(iter.next());
    continue;
  }

}
  const definePropertyResult1 = defineProperty({}, "__esModule", { value: true });
  __copyProps(definePropertyResult1, obj);
  module.exports = definePropertyResult1;
  const _module = require(50);
  if (_module <= null) {
    obj7 = create(getPrototypeOf(_module));
  } else {
    obj7 = {};
  }
  if (!_module) {
    const obj8 = { value: null, enumerable: true };
    obj8.value = _module;
    definePropertyResult2 = defineProperty(obj7, "default", obj8);
  } else {
    definePropertyResult2 = obj7;
  }
  function setRef() { /* body not rendered: F6893 */ }
  __copyProps(definePropertyResult2, _module);
  closure_4 = definePropertyResult2;
  defineProperty(setRef, "name", { value: "setRef", configurable: true });
  defineProperty(composeRefs, "name", { value: "composeRefs", configurable: true });
  defineProperty(useComposedRefs, "name", { value: "useComposedRefs", configurable: true });
}
