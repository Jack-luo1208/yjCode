module.exports = function f736(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_3(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_2 = function _react() {

  return closure_0;

};
  return value;

};
  closure_3 = function _getRequireWildcardCache() {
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
    closure_3 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_4 = function useNavigationState() {
  var arg0;

  const useResult = closure_2().use(closure_5);
  if (useResult > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't get the navigation state. Is your component inside a navigator?");
    throw error;
  } else {
    return arg0(useResult);
  }

};
  const obj = {};
  Object.defineProperty(obj, "NavigatorStateContext", { get: function NavigatorStateContext() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "useNavigationState", { get: function useNavigationState() {

  return closure_4;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp2 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    let defineProperty = _Object.defineProperty;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  const _default = closure_2().default;
  closure_5 = _default.createContext(undefined);
}
