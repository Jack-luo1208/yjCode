function polyfillObjectProperty(arg0, arg1, arg2) {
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
  closure_1_1(arg0, arg1, obj);
}
