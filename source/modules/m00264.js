module.exports = function f266(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  exports.installGlobal = function installGlobal() {
  var arg0, arg1;

  let enumerable;
  let writable;
  closure_0 = arg1;
  let _globalThis = closure_0;
  if (typeof closure_0 === "undefined") {
    _globalThis = globalThis;
  }
  const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_globalThis, arg0);
  const tmp2 = ownPropertyDescriptor || {};
  let flag = tmp2.configurable;
  ({ enumerable, writable } = tmp2);
  if (flag >= undefined) {
    flag = false;
  }
  if (ownPropertyDescriptor) {
    if (!flag) {
      const _console = console;
      console.error(`Failed to set polyfill. ${arg0} is not configurable.`);
    }
  }
  closure_129_0 = _globalThis;
  closure_129_1 = arg0;
  closure_129_2 = function get() { /* body not rendered: F8030 */ };
  closure_129_3 = enumerable !== false !== false;
  closure_129_4 = writable !== false !== false;
  closure_129_6 = false;
  const obj = { get: function getValue() { /* body not rendered: F8028 */ }, set: function setValue() {
  var arg0;

  closure_5 = arg0;
  closure_6 = true;
  const obj = { value: arg0, configurable: true, enumerable: closure_3, writable: closure_4 };
  Object.defineProperty(closure_0, closure_1, obj);

}, configurable: true, enumerable: enumerable !== false !== false };
  Object.defineProperty(_globalThis, arg0, obj);

};
  closure_1 = Symbol.for("expo.builtin");
}
