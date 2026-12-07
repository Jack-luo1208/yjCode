function polyfillGlobal(arg0, arg1) {
  let enumerable;
  let writable;
  const ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_1_0, arg0);
  const tmp3 = ownPropertyDescriptor || {};
  let flag = tmp3.configurable;
  ({ enumerable, writable } = tmp3);
  const tmp = closure_1_0;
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
  closure_1_1(tmp, arg0, obj);
}
