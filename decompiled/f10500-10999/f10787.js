function emit(arg0) {
  const emitResult = closure_1_0.emit(arg0);
  closure_129_0 = emitResult;
  const obj = { type: arg0.type, data: arg0.data, target: arg0.target };
  if ("defaultPrevented" in emitResult) {
    const _Object = Object;
    const obj1 = { defaultPrevented: null, preventDefault: null };
    const obj5 = { enumerable: true, get: null };
    obj5.get = function get() { /* body not rendered: F11160 */ };
    obj1.defaultPrevented = obj5;
    const obj6 = { enumerable: true, value: null };
    obj6.value = emitResult.preventDefault;
    obj1.preventDefault = obj6;
    return Object.defineProperties(obj, obj1);
  } else {
    return obj;
  }
}
