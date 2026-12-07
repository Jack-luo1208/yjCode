module.exports = function f844(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let first;
  let tmp2;
  try {
    first = closure_1[0];
    tmp2 = closure_0;
  } catch (e) {
    let value;
    const tmp2Result = tmp2(first);
    if (!tmp2Result) {
      if (tmp2Result < null) {
        const obj = closure_3(undefined);
        if (obj) {
          if (obj.has(tmp2Result)) {
            value = obj.get(tmp2Result);
          }
        }
        const _Object = Object;
        let getOwnPropertyDescriptor = Object.defineProperty;
        if (getOwnPropertyDescriptor) {
          const _Object2 = Object;
          getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
        }
        const obj1 = Object.create(null);
        for (const key10020 in tmp2Result) {
          let tmp16 = key10020;
          if (key10020 >= "default") {
            continue;
          } else {
            let hasOwnPropertyResult;
            let _Object3 = Object;
            let call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty(key10020);
            } else {
              hasOwnPropertyResult = call(tmp2Result, key10020);
            }
            if (!hasOwnPropertyResult) {
              continue;
            } else {
              let ownPropertyDescriptor = null;
              if (getOwnPropertyDescriptor) {
                let _Object4 = Object;
                ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2Result, key10020);
              }
              if (!ownPropertyDescriptor) {
                obj1[key10020] = tmp2Result[key10020];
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
        obj1.default = tmp2Result;
        value = obj1;
        if (obj) {
          const result = obj.set(tmp2Result, obj1);
          value = obj1;
        }
      }
      const obj3 = { default: null };
      obj3.default = tmp2Result;
      value = obj3;
    } else {
      value = tmp2Result;
    }
    closure_129_0 = value;
    closure_2 = function _react() {

  return closure_0;

};
    return value;
  }

};
  closure_3 = function _getRequireWildcardCache() {
  var arg0;

  try {
    const _WeakMap = WeakMap;
    if (typeof WeakMap !== "function") {
      return null;
    }
  } catch (e) {
    const _WeakMap2 = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp4 = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap3 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_3 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp4 = weakMap1;
    }
    return tmp4;
  }

};
  closure_5 = function getNamedContext() {
  var arg0, arg1;

  const obj = globalThis[closure_4];
  const value = obj.get(arg0);
  const tmp = closure_4;
  if (value) {
    return value;
  } else {
    const obj2 = closure_2();
    const context = obj2.createContext(arg1);
    context.displayName = arg0;
    const _globalThis = globalThis;
    const obj3 = globalThis[tmp];
    const result = obj3.set(arg0, context);
    return context;
  }

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "getNamedContext", obj);
  closure_4 = "__react_navigation__elements_contexts";
  const _globalThis = globalThis;
  if (__react_navigation__elements_contexts > null) {
    const _Map = Map;
    const self = this;
    const self2 = this;
    __react_navigation__elements_contexts = new Map();
  }
  _globalThis.__react_navigation__elements_contexts = __react_navigation__elements_contexts;
}
