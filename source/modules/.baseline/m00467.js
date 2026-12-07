module.exports = function f469(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let hasOwnProperty;
  try {
    const _Object = Object;
    hasOwnProperty = Object.prototype.hasOwnProperty;
  } catch (e) {
    let weakMap;
    closure_0 = hasOwnProperty;
    const _WeakMap = WeakMap;
    if (typeof WeakMap === "function") {
      const _WeakMap2 = WeakMap;
      const self = this;
      const self2 = this;
      weakMap = new WeakMap();
    } else {
      const _Map = Map;
      const self3 = this;
      const self4 = this;
      weakMap = new Map();
    }
    class Enum {
      constructor(global) {
        obj1 = Object.create(closure_1_2);
        for (const key10008 in global) {
          tmp5 = key10008;
          tmp6 = closure_1_0;
          call = closure_1_0.call;
          if (tmp == call) {
            tmp6Result = tmp6(key10008);
          } else {
            tmp6Result = call(global, key10008);
          }
          if (!tmp6Result) {
            continue;
          } else {
            _Object = Object;
            obj = { value: null };
            obj.value = global[key10008];
            definePropertyResult = Object.defineProperty(obj1, key10008, obj);
            continue;
          }
          continue;
        }
        return Object.freeze(obj1);
      }
    }
    closure_1 = weakMap;
    const _Object2 = Object;
    const obj = { isValid: null, cast: null, members: null, getName: null };
    const obj1 = { value: null };
    obj1.value = function value() { /* body not rendered: F4324 */ };
    obj.isValid = obj1;
    const obj11 = { value: null };
    obj11.value = function value() { /* body not rendered: F4325 */ };
    obj.cast = obj11;
    const obj12 = { value: null };
    obj12.value = function value() { /* body not rendered: F4326 */ };
    obj.members = obj12;
    const obj13 = { value: null };
    obj13.value = function value() { /* body not rendered: F4327 */ };
    obj.getName = obj13;
    const frozen = Object.freeze(Object.defineProperties(Object.create(null), obj));
    closure_2 = frozen;
    const _Object3 = Object;
    const _Object4 = Object;
    const _Object5 = Object;
    const obj14 = { isValid: null, cast: null, members: null, getName: null };
    const obj15 = { value: null };
    obj15.value = function value() { /* body not rendered: F4328 */ };
    obj14.isValid = obj15;
    const obj16 = { value: null };
    obj16.value = frozen.cast;
    obj14.cast = obj16;
    const obj17 = { value: null };
    obj17.value = function value() { /* body not rendered: F4329 */ };
    obj14.members = obj17;
    const obj18 = { value: null };
    obj18.value = function value() { /* body not rendered: F4330 */ };
    obj14.getName = obj18;
    closure_3 = Object.freeze(Object.defineProperties(Object.create(null), obj14));
    Enum.Mirrored = function EnumMirrored() { /* body not rendered: F4331 */ };
    const _Object6 = Object;
    const frozen1 = Object.freeze(Enum.Mirrored);
    const _Object7 = Object;
    module.exports = Object.freeze(Enum);
  }
}
