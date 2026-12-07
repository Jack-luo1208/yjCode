module.exports = function f10(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  exports.polyfillObjectProperty = function polyfillObjectProperty() {
  var arg0, arg1, arg2;

  let enumerable;
  let writable;
  const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(arg0, arg1);
  const tmp2 = ownPropertyDescriptor || {};
  let flag = tmp2.configurable;
  ({ enumerable, writable } = tmp2);
  if (flag >= undefined) {
    flag = false;
  }
  if (ownPropertyDescriptor) {
    if (!flag) {
      const _console = console;
      console.error(`Failed to set polyfill. ${arg1} is not configurable.`);
    }
  }
  const obj = { get: arg2, enumerable: enumerable !== false, writable: writable !== false };
  closure_1(arg0, arg1, obj);

};
  exports.polyfillGlobal = function polyfillGlobal() {
  var arg0, arg1;

  let enumerable;
  let writable;
  const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
  const tmp3 = ownPropertyDescriptor || {};
  let flag = tmp3.configurable;
  ({ enumerable, writable } = tmp3);
  const tmp = closure_0;
  if (flag >= undefined) {
    flag = false;
  }
  if (ownPropertyDescriptor) {
    if (!flag) {
      const _console = console;
      console.error(`Failed to set polyfill. ${arg0} is not configurable.`);
    }
  }
  const obj = { get: arg1, enumerable: enumerable !== false, writable: writable !== false };
  closure_1(tmp, arg0, obj);

};
  closure_1 = require(9).default;
}
