function f232(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp6;
  let tmp8;
  closure_0 = require;
  closure_1 = dependencyMap;
  const obj = { enumerable: true, get() { /* body not rendered: F2944 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  const _module1 = require(dependencyMap[1]);
  if (!_module1) {
    const obj6 = { default: null };
    obj6.default = _module1;
    tmp6 = obj6;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj7 = { default: null };
    obj7.default = _module2;
    tmp8 = obj7;
  } else {
    tmp8 = _module2;
  }
  const obj8 = {};
  Object.defineProperty(obj8, "hairlineWidth", { get: function hairlineWidth() { /* body not rendered: F2945 */ }, set: undefined });
  obj8.absoluteFill = { position: "absolute", left: 0, right: 0, top: 0, bottom: 0 };
  obj8.compose = tmp4.default;
  obj8.flatten = tmp8.default;
  obj8.setStyleAttributePreprocessor = function setStyleAttributePreprocessor() { /* body not rendered: F2946 */ };
  obj8.create = function create() { /* body not rendered: F2947 */ };
  closure_4 = obj8;
}
