function installGlobal(arg0, arg1) {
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
  const obj = { get: function getValue() { /* body not rendered: F8028 */ }, set: function setValue() { /* body not rendered: F8029 */ }, configurable: true, enumerable: enumerable !== false !== false };
  Object.defineProperty(_globalThis, arg0, obj);
}
