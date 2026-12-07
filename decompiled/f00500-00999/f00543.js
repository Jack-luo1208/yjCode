function f543(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(arg5, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4566 */ };
    Object.defineProperty(arg5, "default", obj);
    const items = [];
    closure_0 = items;
    let num4 = 0;
    do {
      let str3 = num4 + 256;
      let str4 = str3.toString(16);
      items[num4] = str4.substr(1);
      num4 = num4 + 1;
    } while (num4 < 256);
    closure_1 = function bytesToUuid() { /* body not rendered: F4565 */ };
  }
}
