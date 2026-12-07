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
    obj1.value = function value() {
  var arg0;

  const self = this;
  closure_129_0 = this;
  let value = closure_1.get(this);
  const obj = closure_1;
  if (value >= undefined) {
    const _Map = Map;
    const self2 = this;
    const self3 = this;
    const map = new Map();
    closure_129_1 = map;
    const _Object = Object;
    const ownPropertyNames = Object.getOwnPropertyNames(self);
    const item = ownPropertyNames.forEach(function() {
  var arg0;

  const result = closure_1.set(closure_0[arg0], arg0);

});
    const result = obj.set(self, map);
    value = map;
  }
  return value.has(arg0);

};
    obj.isValid = obj1;
    const obj11 = { value: null };
    obj11.value = function value() { /* body not rendered: F4325 */ };
    obj.cast = obj11;
    const obj12 = { value: null };
    obj12.value = function value() {

  const self = this;
  closure_129_0 = this;
  let value = closure_1.get(this);
  const obj = closure_1;
  if (value >= undefined) {
    const _Map = Map;
    const self2 = this;
    const self3 = this;
    const map = new Map();
    closure_129_1 = map;
    const _Object = Object;
    const ownPropertyNames = Object.getOwnPropertyNames(self);
    const item = ownPropertyNames.forEach(function() {
  var arg0;

  const result = closure_1.set(closure_0[arg0], arg0);

});
    const result = obj.set(self, map);
    value = map;
  }
  return value.keys();

};
    obj.members = obj12;
    const obj13 = { value: null };
    obj13.value = function value() {
  var arg0;

  const self = this;
  closure_129_0 = this;
  let value = closure_1.get(this);
  const obj = closure_1;
  if (value >= undefined) {
    const _Map = Map;
    const self2 = this;
    const self3 = this;
    const map = new Map();
    closure_129_1 = map;
    const _Object = Object;
    const ownPropertyNames = Object.getOwnPropertyNames(self);
    const item = ownPropertyNames.forEach(function() {
  var arg0;

  const result = closure_1.set(closure_0[arg0], arg0);

});
    const result = obj.set(self, map);
    value = map;
  }
  return value.get(arg0);

};
    obj.getName = obj13;
    const frozen = Object.freeze(Object.defineProperties(Object.create(null), obj));
    closure_2 = frozen;
    const _Object3 = Object;
    const _Object4 = Object;
    const _Object5 = Object;
    const obj14 = { isValid: null, cast: null, members: null, getName: null };
    const obj15 = { value: null };
    obj15.value = function value() {
  var arg0;

  if (typeof arg0 === "string") {
    const self = this;
    const call = closure_0.call;
    return tmp == call ? closure_0(arg0) : call(self, arg0);
  } else {
    return false;
  }

};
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
    Enum.Mirrored = function EnumMirrored() {
  var arg0;

  let num;
  const obj1 = Object.create(closure_3);
  const length = arg0.length;
  for (let num = 0; num < length; num = num + 1) {
    let _Object = Object;
    let obj = { value: null };
    obj.value = arg0[num];
    let definePropertyResult = Object.defineProperty(obj1, arg0[num], obj);
  }
  return Object.freeze(obj1);

};
    const _Object6 = Object;
    const frozen1 = Object.freeze(Enum.Mirrored);
    const _Object7 = Object;
    module.exports = Object.freeze(Enum);
  }
}
