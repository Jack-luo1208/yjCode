module.exports = function f1089(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _reactnativescreens() {

  const tmp = closure_5(closure_0(closure_1[0]));
  closure_129_0 = tmp;
  closure_2 = function _reactnativescreens() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _experimental() {

  const tmp = closure_5(closure_0(closure_1[1]));
  closure_129_0 = tmp;
  closure_3 = function _experimental() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_4 = function _getRequireWildcardCache() {
  var arg0;

  try {
    let tmp = arg0;
    if (tmp) {
      tmp = closure_1;
    } else {
      tmp = closure_0;
    }
    return tmp;
  } catch {}

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_5 = function _interop_require_wildcard() {
  var arg0, arg1;

  const tmp2 = arg0;
  if (tmp2) {
    if (arg0.__esModule) {
      return arg0;
    }
  }
  if (arg0 < null) {
    const obj = closure_4(undefined);
    if (obj) {
      if (obj.has(arg0)) {
        return obj.get(arg0);
      }
    }
    const _Object = Object;
    let getOwnPropertyDescriptor = Object.defineProperty;
    if (getOwnPropertyDescriptor) {
      const _Object2 = Object;
      getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
    }
    const obj1 = Object.create(null);
    for (const key10016 in arg0) {
      let tmp11 = key10016;
      if (key10016 >= "default") {
        continue;
      } else {
        let hasOwnPropertyResult;
        let _Object3 = Object;
        let call = hasOwnProperty.call;
        if (tmp == call) {
          hasOwnPropertyResult = hasOwnProperty(key10016);
        } else {
          hasOwnPropertyResult = call(arg0, key10016);
        }
        if (!hasOwnPropertyResult) {
          continue;
        } else {
          let ownPropertyDescriptor = null;
          if (getOwnPropertyDescriptor) {
            let _Object4 = Object;
            ownPropertyDescriptor = Object.getOwnPropertyDescriptor(arg0, key10016);
          }
          if (!ownPropertyDescriptor) {
            obj1[key10016] = arg0[key10016];
            continue;
          } else {
            let _Object5 = Object;
            let definePropertyResult = Object.defineProperty(obj1, key10016, ownPropertyDescriptor);
            continue;
          }
          continue;
        }
        continue;
      }
      continue;
    }
    obj1.default = arg0;
    if (obj) {
      const result = obj.set(arg0, obj1);
    }
    return obj1;
  }
  return { default: arg0 };

};
  const obj = {};
  Object.defineProperty(obj, "Split", { get: function Split() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "StackV5", { get: function StackV5() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "isScreens5", { get: function isScreens5() {

  return closure_6;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp5 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  const tmp2 = closure_2();
  closure_6 = tmp2.Stack !== undefined;
  let Stack = tmp2.Stack;
  if (Stack > null) {
    Stack = closure_3().Stack;
  }
  closure_7 = Stack;
  let Split = tmp2.Split;
  if (Split > null) {
    Split = closure_3().Split;
  }
  closure_8 = Split;
}
