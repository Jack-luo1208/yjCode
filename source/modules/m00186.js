module.exports = function f188(global, require, importDefault, importAll, module, exports, dependencyMap) {
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "default", obj);
  class FormData {
    constructor() {
      obj = Object.create(new.target.prototype);
      obj._parts = [];
      return obj;
    }
    append(global, require) {
      _parts = this._parts;
      items = [, ];
      items[0] = global;
      items[1] = require;
      arr1 = _parts.push(items);
      return;
    }
    getAll(global) {
      closure_0 = global;
      _parts = this._parts;
      found = _parts.filter(() => {
  var arg0;

  let tmp;
  [tmp] = arg0;
  return tmp === closure_0;

});
      return found.map(() => { /* body not rendered: F7926 */ });
    }
    getParts() {
      _parts = this._parts;
      return _parts.map(() => { /* body not rendered: F7927 */ });
    }
  }
  const prototype = FormData.prototype;
  closure_0 = FormData;
}
