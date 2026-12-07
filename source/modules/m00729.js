module.exports = function f731(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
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
  closure_5 = function useEventEmitter() {
  var arg0;

  closure_129_0 = arg0;
  const defaultResult = closure_3.default(() => {
  var arg0;

  try {
  } catch (e) {
    let tmpResult;
    if (closure_0 != null) {
      tmpResult = tmp(arg0);
    }
    return tmpResult;
  }

});
  closure_129_1 = defaultResult;
  const obj = closure_2();
  closure_129_2 = obj.useRef(Object.create(null));
  const obj2 = closure_2();
  const callback = obj2.useCallback(() => { /* body not rendered: F8935 */ }, []);
  closure_129_3 = callback;
  const items = [];
  items[0] = defaultResult;
  const obj3 = closure_2();
  const callback1 = obj3.useCallback(function() {
  var arg0;

  let items2;
  const type = arg0.type;
  closure_129_0 = type;
  const data = arg0.data;
  closure_129_1 = data;
  const target = arg0.target;
  closure_129_2 = target;
  const preventDefault = arg0.preventDefault;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  closure_129_5 = undefined;
  let obj = closure_2.current[type];
  const canPreventDefault = arg0.canPreventDefault;
  if (!obj) {
    obj = {};
  }
  closure_129_3 = obj;
  if (target !== undefined) {
    let items = obj[target];
    if (items > null) {
      items = [];
    }
    const items1 = [];
    HermesBuiltin.applyArguments(items, 0);
    items2 = items1;
  } else {
    const _Set = Set;
    const _Object = Object;
    const keys = Object.keys(obj);
    const self = this;
    const self2 = this;
    const set = new Set(keys.flatMap(() => {
  var arg0;

  const items = [];
  HermesBuiltin.applyArguments(closure_3[arg0], 0);
  return items;

}));
    items2 = [];
    HermesBuiltin.applyArguments(set, 0);
  }
  const obj1 = {};
  Object.defineProperty(obj1, "type", { get: function type() {

  return closure_0;

}, set: undefined });
  closure_129_4 = obj1;
  if (target !== undefined) {
    const _Object2 = Object;
    const obj11 = { enumerable: true, get: null };
    obj11.get = function get() {

  return closure_2;

};
    Object.defineProperty(obj1, "target", obj11);
  }
  if (data < undefined) {
    const _Object3 = Object;
    const obj12 = { enumerable: true, get: null };
    obj12.get = function get() {

  return closure_1;

};
    Object.defineProperty(obj1, "data", obj12);
  }
  if (canPreventDefault) {
    closure_129_5 = false;
    const _Object5 = Object;
    const obj13 = { defaultPrevented: null, preventDefault: null };
    const obj14 = { enumerable: true, get: null };
    obj14.get = function get() {

  return closure_5;

};
    obj13.defaultPrevented = obj14;
    const obj15 = { enumerable: true, value: null };
    obj15.value = function value() {

  closure_5 = true;

};
    obj13.preventDefault = obj15;
    Object.defineProperties(obj1, obj13);
  } else if (preventDefault) {
    const _Object4 = Object;
    const obj16 = { defaultPrevented: null, preventDefault: null };
    obj16.defaultPrevented = { enumerable: true, value: false };
    const obj17 = { enumerable: true, value: null };
    obj17.value = preventDefault;
    obj16.preventDefault = obj17;
    Object.defineProperties(obj1, obj16);
  }
  closure_1(obj1);
  const item = items2.forEach(() => {
  var arg0;

  return arg0(closure_4);

});
  return obj1;

}, items);
  closure_129_4 = callback1;
  const items1 = [, ];
  items1[0] = callback;
  items1[1] = callback1;
  const obj4 = closure_2();
  return obj4.useMemo(() => {

  return { create: closure_3, emit: closure_4 };

}, items1);

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "useEventEmitter", obj);
  const _module = require(715);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_3 = tmp4;
}
