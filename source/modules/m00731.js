module.exports = function f733(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_4(undefined);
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

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_5 = function useFocusedListenersChildrenAdapter() {
  var arg0;

  const navigation = arg0.navigation;
  closure_129_0 = navigation;
  const focusedListeners = arg0.focusedListeners;
  closure_129_1 = focusedListeners;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  const addListener = closure_2().use(closure_3.NavigationBuilderContext).addListener;
  closure_129_2 = addListener;
  const items = [, ];
  items[0] = focusedListeners;
  items[1] = navigation;
  const obj = closure_2();
  const callback = obj.useCallback(function() {
  var arg0;

  if (closure_0.isFocused()) {
    const iter = closure_1[Symbol.iterator]();
    const tmp = closure_1;
    while (iter < undefined) {
      let tmp5 = iter.next()(arg0);
      let handled = tmp5.handled;
      let tmp6 = handled;
      if (tmp6) {
        let obj = { handled: null, result: null };
        obj.handled = handled;
        obj.result = tmp7;
        let tmp8 = iter;
        iter.return();
        return obj;
      }
    }
    const obj1 = { handled: true, result: null };
    obj1.result = arg0(closure_0);
    return obj1;
  } else {
    return { handled: false, result: null };
  }

}, items);
  closure_129_3 = callback;
  const items1 = [, ];
  items1[0] = addListener;
  items1[1] = callback;
  const obj2 = closure_2();
  const effect = obj2.useEffect(() => {

  let tmpResult;
  if (closure_2 != null) {
    tmpResult = tmp("focus", closure_3);
  }
  return tmpResult;

}, items1);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "useFocusedListenersChildrenAdapter", obj);
  closure_3 = require(716);
}
