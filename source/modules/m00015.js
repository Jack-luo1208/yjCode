module.exports = function f17(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  exports.createHTMLCollection = function createHTMLCollection() {
  var arg0;

  let length;
  const tmp = closure_2;
  if (typeof closure_2 !== "function") {
    const merged = Object.assign();
  }
  const obj = Object.create(tmp.prototype);
  let num = 0;
  if (0 < arg0.length) {
    do {
      let tmp3 = closure_1;
      closure_1.value = arg0[num];
      let _Object = Object;
      let definePropertyResult = Object.defineProperty(obj, num, closure_1);
      num = num + 1;
      length = arg0.length;
    } while (num < length);
  }
  obj._length = arg0.length;
  return obj;

};
  const obj1 = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "HTMLCollection_public", obj1);
  closure_0 = require(14);
  closure_1 = { value: {}, enumerable: true, configurable: false, writable: false };
  class HTMLCollection {
    constructor(global) {
      obj = Object.create(new.target.prototype);
      num = 0;
      if (0 < global.length) {
        do {
          tmp2 = closure_1_1;
          closure_1_1.value = global[num];
          _Object = Object;
          definePropertyResult = Object.defineProperty(obj, num, closure_1_1);
          num = num + 1;
          length = global.length;
        } while (num < length);
      }
      obj._length = global.length;
      return obj;
    }
    item(global) {
      if (global >= 0) {
        if (global < this._length) {
          return this[global];
        }
      }
      return null;
    }
    namedItem(global) {
      return null;
    }
  }
  const prototype = HTMLCollection.prototype;
  const _module = require(11);
  Object.defineProperty(prototype, "length", { get: function length() { /* body not rendered: F1277 */ }, set: undefined });
  const fn = function() {

  return closure_0.createValueIterator(this);

};
  HermesBuiltin.spawnAsync(iterator, 0);
  prototype[iterator] = fn;
  closure_2 = HTMLCollection;
  _module.setPlatformObject(HTMLCollection);
  closure_3 = tmp6;
  tmp6.prototype = HTMLCollection.prototype;
}
