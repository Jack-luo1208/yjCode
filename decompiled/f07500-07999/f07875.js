function define(arg0, arg1, arg2) {
  let _Object;
  try {
    _Object = Object;
  } catch (e) {
    const obj = { value: null, enumerable: true, configurable: true, writable: true };
    obj.value = arg2;
    _Object.defineProperty(arg0, arg1, obj);
    return arg0[arg1];
  }
}
