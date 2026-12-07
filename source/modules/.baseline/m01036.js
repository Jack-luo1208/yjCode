module.exports = function f1038(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let definePropertyResult2;
  let obj7;
  function composeRefs() { /* body not rendered: F6894 */ }
  closure_5 = composeRefs;
  function useComposedRefs() { /* body not rendered: F6895 */ }
  closure_6 = useComposedRefs;
  closure_0 = defineProperty;
  closure_1 = Object.getOwnPropertyDescriptor;
  closure_2 = Object.getOwnPropertyNames;
  closure_3 = Object.prototype.hasOwnProperty;
  const obj = {};
  const obj1 = { composeRefs() { /* body not rendered: F6897 */ }, useComposedRefs() { /* body not rendered: F6898 */ } };
  for (const key10023 in obj1) {
    let tmp9 = key10023;
    let obj6 = { get: null, enumerable: true };
    obj6.get = obj1[key10023];
    let definePropertyResult = defineProperty(obj, key10023, obj6);
    continue;
  }
  function __copyProps() { /* body not rendered: F6896 */ }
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
