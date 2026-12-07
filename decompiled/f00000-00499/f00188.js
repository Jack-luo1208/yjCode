function f188(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F2725 */ } };
  Object.defineProperty(arg5, "default", obj);
  class FormData {
    constructor() {
      obj = Object.create(new.target.prototype);
      obj._parts = [];
      return obj;
    }
    append(arg0, arg1) {
      _parts = this._parts;
      items = [, ];
      items[0] = arg0;
      items[1] = arg1;
      arr1 = _parts.push(items);
      return;
    }
    getAll(arg0) {
      closure_0 = arg0;
      _parts = this._parts;
      found = _parts.filter(() => { /* body not rendered: F7925 */ });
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
