module.exports = function f145(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_6 = function structuredCloneInternal() { /* body not rendered: F2430 */ };
  } catch (e) {
    let tmp8;
    closure_7 = function structuredClone() { /* body not rendered: F2431 */ };
    closure_9 = function isNonSerializableObject() { /* body not rendered: F2432 */ };
    const _Object = Object;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F2433 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(142);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    closure_1 = require(11);
    const _Set = Set;
    const self = this;
    const self2 = this;
    const set = new Set(["Error", "EvalError", "RangeError", "ReferenceError", "SyntaxError", "TypeError", "URIError"]);
    closure_2 = set;
    const _Number = Number;
    const items = [, , , ];
    items[0] = Number;
    const _String = String;
    items[1] = String;
    const _Boolean = Boolean;
    items[2] = Boolean;
    const _Date = Date;
    items[3] = Date;
    closure_3 = items;
    const _Object3 = Object;
    closure_4 = Object.prototype;
    const _Map = Map;
    const self3 = this;
    const self4 = this;
    const map = new Map();
    closure_5 = map;
    const _Symbol = Symbol;
    const SymbolResult = Symbol("nonSerializableObject");
    closure_8 = SymbolResult;
    const _WeakMap = WeakMap;
    WeakMap.prototype[SymbolResult] = true;
    const _WeakSet = WeakSet;
    WeakSet.prototype[SymbolResult] = true;
    Promise.prototype[SymbolResult] = true;
  }
}
