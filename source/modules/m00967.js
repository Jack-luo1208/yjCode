module.exports = function f969(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactnative() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  const _Object = Object;
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "Color", obj);
  closure_3 = require(968);
  const _module = require(969);
  closure_129_0 = _module;
  closure_129_1 = exports;
  const keys = Object.keys(_module);
  const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    const call = hasOwnProperty.call;
    const tmp3 = closure_1;
    if (!(tmp == call ? hasOwnProperty(arg0) : call(tmp3, arg0))) {
      const _Object2 = Object;
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10797 */ };
      Object.defineProperty(tmp3, arg0, obj);
    }
  }

});
  const _module1 = require(970);
  closure_130_0 = _module1;
  closure_130_1 = exports;
  const keys1 = Object.keys(_module1);
  const item1 = keys1.forEach(() => { /* body not rendered: F9422 */ });
  const _module2 = require(971);
  closure_131_0 = _module2;
  closure_131_1 = exports;
  const keys2 = Object.keys(_module2);
  const item2 = keys2.forEach(() => { /* body not rendered: F9422 */ });
  const _module3 = require(972);
  closure_132_0 = _module3;
  closure_132_1 = exports;
  const keys3 = Object.keys(_module3);
  const item3 = keys3.forEach(() => { /* body not rendered: F9422 */ });
  const _module4 = require(973);
  closure_133_0 = _module4;
  closure_133_1 = exports;
  const keys4 = Object.keys(_module4);
  const item4 = keys4.forEach(() => { /* body not rendered: F9422 */ });
  const obj1 = { get() { /* body not rendered: F6580 */ } };
  const proxy = new Proxy({}, obj1);
  closure_4 = proxy;
  const obj9 = { get() {
  var arg0, arg1;

  return closure_2().PlatformColor("?attr/" + arg1);

} };
  const proxy1 = new Proxy({}, obj9);
  closure_5 = proxy1;
  const obj10 = { get() {
  var arg0, arg1;

  return closure_3.Material3Color(arg1);

} };
  const proxy2 = new Proxy({}, obj10);
  closure_6 = proxy2;
  const obj11 = { get() {
  var arg0, arg1;

  return closure_3.Material3DynamicColor(arg1);

} };
  const proxy3 = new Proxy({}, obj11);
  closure_7 = proxy3;
  const obj12 = {};
  Object.defineProperty(obj12, "attr", { get: function attr() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj12, "material", { get: function material() {

  return closure_6;

}, set: undefined });
  Object.defineProperty(obj12, "dynamic", { get: function dynamic() {

  return closure_7;

}, set: undefined });
  const obj13 = { get() {
  var arg0, arg1;

  if (arg1 in arg0) {
    return arg0[arg1];
  } else {
    return closure_2().PlatformColor("@android:color/" + arg1);
  }

} };
  const proxy4 = new Proxy(obj12, obj13);
  closure_8 = proxy4;
  const obj14 = {};
  Object.defineProperty(obj14, "ios", { get: function ios() {

  return closure_4;

}, set: undefined });
  Object.defineProperty(obj14, "android", { get: function android() {

  return closure_8;

}, set: undefined });
  closure_9 = obj14;
}
