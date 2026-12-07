function f236(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp6;
  const obj = { enumerable: true, get() { /* body not rendered: F2954 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_1 = require(dependencyMap[1]);
  const _module1 = require(dependencyMap[2]);
  if (!_module1) {
    const obj5 = { default: null };
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = require(dependencyMap[3]);
  closure_3 = [];
  const _default = tmp6.default;
  _default.addListener("hardwareBackPress", () => { /* body not rendered: F2955 */ });
  const obj6 = { exitApp() { /* body not rendered: F2956 */ }, addEventListener() { /* body not rendered: F2957 */ } };
  closure_4 = obj6;
  closure_5 = obj6;
}
