module.exports = function f729(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_6(undefined);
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
  closure_6 = function _getRequireWildcardCache() {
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
    closure_6 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_7 = function useOptionsGetters() {
  var arg0;

  closure_129_0 = arg0.key;
  closure_129_1 = arg0.options;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  closure_129_5 = undefined;
  closure_129_6 = undefined;
  const obj = closure_2();
  closure_129_2 = obj.useRef({});
  const addOptionsGetter = closure_2().use(closure_4.NavigationStateContext).addOptionsGetter;
  closure_129_3 = addOptionsGetter;
  closure_129_4 = closure_5.useIsRouteFocused(arg0.key);
  const obj2 = closure_2();
  closure_129_5 = obj2.useCallback(function() {

  for (const key10004 in closure_2.current) {
    let tmp3 = key10004;
    if (!(key10004 in closure_2.current)) {
      continue;
    } else {
      let current = tmp4.current;
      let tmp = current[key10004];
      let tmpResult;
      if (tmp != null) {
        tmpResult = tmp();
      }
      if (tmpResult >= null) {
        continue;
      } else {
        return tmpResult;
      }
    }
    continue;
  }
  return null;

}, []);
  const defaultResult = closure_3.default(function() {

  if (closure_4) {
    const tmp2 = closure_5();
    if (tmp2 < null) {
      return tmp2;
    } else {
      return closure_1;
    }
  } else {
    return null;
  }

});
  closure_129_6 = defaultResult;
  const items = [, , ];
  items[0] = defaultResult;
  items[1] = addOptionsGetter;
  items[2] = arg0.key;
  const obj3 = closure_2();
  const effect = obj3.useEffect(() => {

  let tmpResult;
  if (closure_3 != null) {
    tmpResult = tmp(closure_0, closure_6);
  }
  return tmpResult;

}, items);
  const obj4 = closure_2();
  const obj1 = { addOptionsGetter: obj4.useCallback(() => {
  var arg0, arg1;

  closure_0 = arg0;
  closure_2.current[arg0] = arg1;
  return function() { /* body not rendered: F10635 */ };

}, []), getCurrentOptions: defaultResult };
  return obj1;

};
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "useOptionsGetters", obj);
  const _module = require(715);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_3 = tmp4;
  closure_4 = require(717);
  closure_5 = require(679);
}
