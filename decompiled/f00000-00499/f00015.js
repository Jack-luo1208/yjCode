function f15(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1263 */ } };
  Object.defineProperty(exports, "default", obj);
  exports.createDOMRectList = function createDOMRectList() { /* body not rendered: F1262 */ };
  const obj1 = { enumerable: true, get() { /* body not rendered: F1264 */ } };
  Object.defineProperty(exports, "DOMRectList_public", obj1);
  closure_0 = require(dependencyMap[0]);
  closure_3 = _length;
  class DOMRectList {
    constructor(arg0) {
      obj1 = Object.create(new.target.prototype);
      tmp2 = closure_1_3;
      if (tmp2 in obj1) {
        str = "Cannot initialize private field twice.";
        merged = Object.assign();
        return;
      } else {
        obj1[undefined] = tmp2;
        tmp3 = global;
        num = 0;
        tmp4 = globalThis;
        num2 = 1;
        if (0 < global.length) {
          do {
            _Object = Object;
            obj = { value: null, enumerable: true, configurable: false, writable: false };
            obj.value = global[num];
            definePropertyResult = Object.defineProperty(obj1, num, obj);
            num = num + 1;
            length = global.length;
          } while (num < length);
        }
        tmp6 = closure_1_3;
        obj1[closure_1_3] = global.length;
        return obj1;
      }
    }
    item(arg0) {
      if (global >= 0) {
        tmp = closure_1_3;
        if (global < this[closure_1_3]) {
          return this[global];
        }
      }
      return null;
    }
  }
  const prototype = DOMRectList.prototype;
  const _module = require(dependencyMap[1]);
  Object.defineProperty(prototype, "length", { get: function length() { /* body not rendered: F1266 */ }, set: undefined });
  const fn = () => { /* body not rendered: F1268 */ };
  HermesBuiltin.spawnAsync(iterator, 0);
  prototype[iterator] = fn;
  closure_1 = DOMRectList;
  _module.setPlatformObject(DOMRectList);
  closure_2 = tmp6;
  tmp6.prototype = DOMRectList.prototype;
}
