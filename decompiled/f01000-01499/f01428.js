function genModule(arg0, arg1) {
  let arr;
  let obj;
  let tmp3;
  closure_0 = arg1;
  if (arg0) {
    [obj, tmp3, arr, , ] = arg0;
    let tmp6 = !obj.startsWith("RCT");
    const startsWithResult = obj.startsWith("RCT");
    const tmp4 = closure_2;
    if (tmp6) {
      tmp6 = !obj.startsWith("RK");
    }
    tmp4(tmp6, `Module name prefixes should've been stripped by the native side but wasn't for ${obj}`);
    if (!tmp3) {
      if (!arr) {
        const obj1 = { name: null };
        obj1.name = obj;
        return obj1;
      }
    }
    const obj5 = {};
    closure_4 = obj5;
    if (arr) {
      const item = arr.forEach(function() { /* body not rendered: F7694 */ });
    }
    const _Object = Object;
    const merged = Object.assign(obj5, tmp3);
    if (obj5.getConstants > null) {
      obj5.getConstants = function getConstants() { /* body not rendered: F7695 */ };
    } else {
      const _console = console;
      const _HermesInternal = HermesInternal;
      console.warn("Unable to define method 'getConstants()' on NativeModule '" + obj + "'. NativeModule '" + obj + "' already has a constant or method called 'getConstants'. Please remove it.");
    }
    const obj6 = { name: null, module: null };
    obj6.name = obj;
    obj6.module = obj5;
    return obj6;
  } else {
    return null;
  }
}
