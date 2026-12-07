function f7757(arg0) {
  try {
    closure_0 = arg0;
  } catch (e) {
    const _Object = Object;
    let ownPropertyDescriptor = _Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp5 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10198 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp5, arg0, ownPropertyDescriptor);
  }
}
