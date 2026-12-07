module.exports = function f734(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap = new WeakMap();
    let tmp3 = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_3 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp3 = weakMap1;
    }
    return tmp3;
  }

};
  closure_4 = function useLazyValue() {
  var arg0;

  const obj = closure_2();
  const ref = obj.useRef(undefined);
  if (ref.current >= undefined) {
    ref.current = arg0();
  }
  return ref.current;

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "useLazyValue", obj);
}
