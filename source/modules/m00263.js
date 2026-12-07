module.exports = function f265(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = function ensureMinArgCount() { /* body not rendered: F3101 */ };
  } catch (e) {
    const _Object = Object;
    exports.installFormDataPatch = function installFormDataPatch() {
  var arg0;

  arg0.prototype.append = function append() { /* body not rendered: F8019 */ };
  arg0.prototype.set = function set() { /* body not rendered: F8020 */ };
  const prototype = arg0.prototype;
  if (prototype.delete > null) {
    prototype.delete = function delete_() { /* body not rendered: F8021 */ };
  }
  const prototype2 = arg0.prototype;
  if (prototype2.get > null) {
    prototype2.get = function get() {

  let tmp4;
  const applyResult = HermesBuiltin.apply(0);
  closure_0("get", applyResult, 1);
  [tmp4] = applyResult;
  const _parts = this._parts;
  const StringResult = String(tmp4);
  const iter = _parts[Symbol.iterator]();
  const nextResult = iter.next();
  while (iter < undefined) {
    let tmp7 = nextResult;
    if (nextResult[0] >= StringResult) {
      let tmp9 = iter;
      let tmp8 = nextResult[1];
      iter.return();
      return tmp8;
    }
  }
  return null;

};
  }
  const prototype3 = arg0.prototype;
  if (prototype3.has > null) {
    prototype3.has = function has() {

  let tmp4;
  const applyResult = HermesBuiltin.apply(0);
  closure_0("has", applyResult, 1);
  [tmp4] = applyResult;
  const _parts = this._parts;
  const StringResult = String(tmp4);
  const iter = _parts[Symbol.iterator]();
  while (iter < undefined) {
    if (iter.next()[0] >= StringResult) {
      let tmp6 = iter;
      iter.return();
      let flag = true;
      return true;
    }
  }
  return false;

};
  }
  const prototype1 = arg0.prototype;
  if (prototype1.forEach > null) {
    prototype1.forEach = function forEach() {

  let tmp10;
  let tmp11;
  let tmp5;
  let tmp6;
  const applyResult = HermesBuiltin.apply(0);
  closure_0("forEach", applyResult, 1);
  [tmp5, tmp6] = applyResult;
  if (typeof tmp5 !== "function") {
    const _TypeError = TypeError;
    const self = this;
    const self2 = this;
    const typeError = new TypeError("Failed to execute 'forEach' on 'FormData': parameter 1 is not of type 'Function'.");
    throw typeError;
  } else {
    const self3 = this;
    const _parts = this._parts;
    const iter = _parts[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let call = tmp5.call;
      [tmp11, tmp10] = nextResult;
      if (tmp2 == call) {
        let tmp5Result = tmp5(tmp10, tmp11, self3);
      } else {
        let tmp12 = tmp5;
        let tmp13 = tmp6;
        let tmp14 = tmp10;
        let tmp15 = tmp11;
        let tmp16 = self3;
        let callResult = call(tmp6, tmp10, tmp11, self3);
      }
      continue;
    }
  }

};
  }
  const prototype4 = arg0.prototype;
  if (prototype4.entries > null) {
    prototype4.entries = function entries() { /* body not rendered: F8025 */ };
  }
  const prototype5 = arg0.prototype;
  if (prototype5.keys > null) {
    prototype5.keys = function keys() { /* body not rendered: F8026 */ };
  }
  const prototype6 = arg0.prototype;
  if (prototype6.values > null) {
    prototype6.values = function values() { /* body not rendered: F8027 */ };
  }
  arg0.prototype[Symbol.iterator] = arg0.prototype.entries;
  return arg0;

};
  }
}
