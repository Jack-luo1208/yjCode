function createTurboModuleToExpoProxy(arg0, arg1) {
  closure_0 = arg0;
  if (arg0) {
    const obj = { __turboModule: null };
    obj.__turboModule = arg0;
    closure_1 = obj;
    const _Object = Object;
    const _Object2 = Object;
    const keys = Object.keys(Object.getPrototypeOf(arg0));
    const item = keys.forEach(() => { /* body not rendered: F8513 */ });
    if (arg0.getConstants) {
      const constants = arg0.getConstants();
      closure_2 = constants;
      const _Object3 = Object;
      const keys1 = Object.keys(constants);
      const item1 = keys1.forEach(() => { /* body not rendered: F8514 */ });
    }
    obj.addListener = function addListener() { /* body not rendered: F8515 */ };
    return obj;
  } else {
    return null;
  }
}
