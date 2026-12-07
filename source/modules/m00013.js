module.exports = function f15(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  exports.createDOMRectList = function createDOMRectList() {
  var arg0;

  let length;
  const tmp = closure_1;
  if (typeof closure_1 !== "function") {
    const merged = Object.assign();
  }
  const obj1 = Object.create(tmp.prototype);
  if (closure_3 in obj1) {
    const merged1 = Object.assign();
  } else {
    obj1[undefined] = tmp3;
    let num = 0;
    if (0 < arg0.length) {
      do {
        let _Object = Object;
        let obj = { value: null, enumerable: true, configurable: false, writable: false };
        obj.value = arg0[num];
        let definePropertyResult = Object.defineProperty(obj1, num, obj);
        num = num + 1;
        length = arg0.length;
      } while (num < length);
    }
    obj1[closure_3] = arg0.length;
    return obj1;
  }

};
  const obj1 = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "DOMRectList_public", obj1);
  closure_0 = require(14);
  closure_3 = _length;
  class DOMRectList {
    constructor(global) {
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
    item(global) {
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
  const _module = require(11);
  Object.defineProperty(prototype, "length", { get: function length() {

  return this[closure_3];

}, set: undefined });
  const fn = () => {

  return closure_0.createValueIterator(this);

};
  HermesBuiltin.spawnAsync(iterator, 0);
  prototype[iterator] = fn;
  closure_1 = DOMRectList;
  _module.setPlatformObject(DOMRectList);
  closure_2 = tmp6;
  tmp6.prototype = DOMRectList.prototype;
}
