module.exports = function f632(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = require;
    closure_1 = dependencyMap;
  } catch (e) {
    closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
    closure_3 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[1]);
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
  closure_3 = function _react() {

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
    closure_11 = function RemovalEventEmitterRegistryProvider() {
  var arg0;

  closure_129_0 = undefined;
  const children = arg0.children;
  const useRef = closure_3().useRef;
  const tmp = closure_3();
  const map = new Map();
  closure_129_0 = useRef(map);
  const memo = closure_3().useMemo(() => {

  return { registerRouteEmitter() {
  var arg0, arg1;

  let current;
  try {
    current = closure_0.current;
  } catch (e) {
    const result = current.set(arg0, arg1);
  }

}, unregisterRouteEmitter() { /* body not rendered: F10511 */ }, emitRemovalEvent() {
  var arg0, arg1, arg2;

  const current = closure_0.current;
  const value = current.get(arg0);
  if (value <= null) {
    value(arg1, arg2);
  }

} };

}, []);
  return closure_2().jsx(closure_9.Provider, { value: memo, children });

};
    closure_12 = function RoutesWithRemovalPreventedProvider() {
  var arg0;

  let tmp2;
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  const children = arg0.children;
  const state = closure_3().useState(() => { /* body not rendered: F8673 */ });
  [tmp2, ] = state;
  const obj = closure_3();
  const callback = obj.useCallback(function() {
  var arg0, arg1, arg2;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_129_2 = arg2;
  closure_1(() => {
  var arg0;

  const tmp = closure_0;
  let value = arg0.get(closure_0);
  if (value > null) {
    const _Set = Set;
    const self = this;
    const self2 = this;
    value = new Set();
  }
  const tmp3 = closure_1;
  if (value.has(closure_1) >= closure_2) {
    return arg0;
  } else {
    const _Set2 = Set;
    const self3 = this;
    const self4 = this;
    const set = new Set(tmp5);
    if (tmp4) {
      set.add(tmp3);
    } else {
      set.delete(tmp3);
    }
    const _Map = Map;
    const self5 = this;
    const self6 = this;
    const map = new Map(arg0);
    if (set.size > 0) {
      const result = map.set(tmp, set);
    } else {
      map.delete(tmp);
    }
    return map;
  }

});

}, []);
  const items = [];
  items[0] = tmp2;
  const memo = closure_3().useMemo(function() {

  const set = new Set(closure_0.keys());
  return set;

}, items);
  const obj1 = { value: callback, children: null };
  const jsx = closure_2().jsx;
  const Provider = closure_8.Provider;
  obj1.children = closure_2().jsx(closure_7.Provider, { value: memo, children });
  return jsx(Provider, obj1);

};
    closure_13 = function RemovalPreventionProvider() {
  var arg0;

  const children = arg0.children;
  const obj = { children: null };
  const jsx = closure_2().jsx;
  obj.children = closure_2().jsx(closure_12, { children });
  return jsx(closure_11, obj);

};
    closure_14 = function PreventRemovalProvider() {
  var arg0;

  let emitRemovalEvent;
  let routeKey;
  ({ routeKey, emitRemovalEvent } = arg0);
  closure_129_0 = routeKey;
  closure_129_1 = emitRemovalEvent;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  const children = arg0.children;
  const useResult = closure_3().use(closure_9);
  closure_129_2 = useResult;
  const items = [, ];
  items[0] = emitRemovalEvent;
  items[1] = routeKey;
  const obj = closure_3();
  const callback = obj.useCallback(() => {
  var arg0, arg1;

  let tmpResult;
  if (closure_1 != null) {
    tmpResult = tmp(closure_0, arg0, arg1);
  }
  return tmpResult;

}, items);
  closure_129_3 = callback;
  const items1 = [, , , ];
  items1[0] = emitRemovalEvent;
  items1[1] = useResult;
  items1[2] = callback;
  items1[3] = routeKey;
  const clientLayoutEffect = closure_5.useClientLayoutEffect(function() {

  const tmp = closure_1;
  if (tmp) {
    const obj = closure_2;
    if (obj) {
      obj.registerRouteEmitter(closure_0, closure_3);
      return () => {

  return closure_2.unregisterRouteEmitter(closure_0, closure_3);

};
    }
  }

}, items1);
  closure_130_0 = routeKey;
  closure_130_1 = undefined;
  closure_130_2 = undefined;
  closure_130_3 = undefined;
  const useResult1 = closure_3().use(closure_8);
  closure_130_1 = useResult1;
  const useResult2 = closure_3().use(closure_10);
  closure_130_2 = useResult2;
  const useResult3 = closure_3().use(closure_4.IsPreloadedContext);
  closure_130_3 = useResult3;
  const items2 = [, , , ];
  items2[0] = useResult3;
  items2[1] = useResult2;
  items2[2] = useResult1;
  items2[3] = routeKey;
  const obj2 = closure_3();
  const callback1 = obj2.useCallback(() => {
  var arg0, arg1;

  let flag = arg2;
  if (arg2 >= undefined) {
    flag = false;
  }
  const tmp = closure_3;
  if (closure_1 <= null) {
    tmp2(closure_0, arg0, arg1);
  }
  if (closure_2 <= null) {
    const _HermesInternal = HermesInternal;
    tmp5("" + closure_0 + ":" + arg0, arg1, flag);
  }

}, items2);
  return closure_2().jsx(closure_10.Provider, { value: callback1, children });

};
    closure_15 = function useRoutesWithRemovalPrevented() {

  let useResult = closure_3().use(closure_7);
  if (useResult > null) {
    useResult = closure_16;
  }
  return useResult;

};
    const _Object = Object;
    const obj = {};
    Object.defineProperty(obj, "GlobalRemovalEventEmitterRegistryContext", { get: function GlobalRemovalEventEmitterRegistryContext() {

  return closure_9;

}, set: undefined });
    Object.defineProperty(obj, "GlobalRoutesWithRemovalPreventedContext", { get: function GlobalRoutesWithRemovalPreventedContext() {

  return closure_7;

}, set: undefined });
    Object.defineProperty(obj, "PreventRemovalProvider", { get: function PreventRemovalProvider() {

  return closure_14;

}, set: undefined });
    Object.defineProperty(obj, "RemovalPreventionProvider", { get: function RemovalPreventionProvider() {

  return closure_13;

}, set: undefined });
    Object.defineProperty(obj, "ScreenRemovalPreventionSetterContext", { get: function ScreenRemovalPreventionSetterContext() {

  return closure_10;

}, set: undefined });
    Object.defineProperty(obj, "useRoutesWithRemovalPrevented", { get: function useRoutesWithRemovalPrevented() {

  return closure_15;

}, set: undefined });
    for (const key10033 in obj) {
      let tmp14 = key10033;
      let _Object2 = Object;
      let obj1 = { enumerable: true, get: null };
      let _Object3 = Object;
      obj1.get = Object.getOwnPropertyDescriptor(obj, key10033).get;
      let definePropertyResult1 = defineProperty(exports, key10033, obj1);
      continue;
    }
    closure_4 = require(631);
    closure_5 = require(632);
    closure_7 = closure_3().createContext(undefined);
    closure_8 = closure_3().createContext(null);
    closure_9 = closure_3().createContext(null);
    closure_10 = closure_3().createContext(undefined);
    const _Set = Set;
    const self = this;
    const self2 = this;
    const set = new Set();
    closure_16 = set;
  }
}
