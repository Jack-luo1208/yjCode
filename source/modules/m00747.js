module.exports = function f749(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
        const obj = closure_6(undefined);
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
  closure_7 = function useBuildHref() {

  const useResult = closure_2().use(closure_3.NavigationHelpersContext);
  closure_0 = useResult;
  const useResult1 = closure_2().use(closure_3.NavigationRouteContext);
  closure_1 = useResult1;
  const useResult2 = closure_2().use(closure_4.NavigatorStateContext);
  closure_2 = useResult2;
  const options = closure_2().use(closure_5.LinkingContext).options;
  closure_3 = options;
  const stateForPath = closure_3.useStateForPath();
  closure_4 = stateForPath;
  let getPathFromState;
  const tmp = closure_3;
  if (options != null) {
    getPathFromState = options.getPathFromState;
  }
  if (getPathFromState > null) {
    getPathFromState = tmp.getPathFromState;
  }
  closure_5 = getPathFromState;
  let config;
  const useCallback = closure_2().useCallback;
  if (options != null) {
    config = options.config;
  }
  const items = [, , , , , ];
  items[0] = config;
  let key;
  if (useResult1 != null) {
    key = useResult1.key;
  }
  items[1] = key;
  items[2] = useResult;
  items[3] = useResult2;
  items[4] = stateForPath;
  items[5] = getPathFromState;
  return useCallback(() => { /* body not rendered: F8976 */ }, items);

};
  closure_9 = function useLinkBuilder() {

  const tmp = closure_7();
  if (typeof closure_8 !== "function") {
    const merged = Object.assign();
  }
  const options = closure_2().use(closure_5.LinkingContext).options;
  closure_0 = options;
  let getStateFromPath;
  if (options != null) {
    getStateFromPath = options.getStateFromPath;
  }
  if (getStateFromPath > null) {
    getStateFromPath = closure_3.getStateFromPath;
  }
  closure_1 = getStateFromPath;
  let config;
  const useCallback = closure_2().useCallback;
  if (options != null) {
    config = options.config;
  }
  const items = [, ];
  items[0] = config;
  items[1] = getStateFromPath;
  const obj = { buildHref: tmp, buildAction: useCallback(() => { /* body not rendered: F8978 */ }, items) };
  return obj;

};
  const obj = {};
  Object.defineProperty(obj, "useBuildAction", { get: function useBuildAction() {

  return closure_8;

}, set: undefined });
  Object.defineProperty(obj, "useBuildHref", { get: function useBuildHref() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "useLinkBuilder", { get: function useLinkBuilder() {

  return closure_9;

}, set: undefined });
  for (const key10023 in obj) {
    let tmp2 = key10023;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10023).get;
    let definePropertyResult1 = defineProperty(exports, key10023, obj1);
    continue;
  }
  closure_3 = require(637);
  closure_4 = require(734);
  closure_5 = require(634);
  closure_8 = function useBuildAction() {

  const options = closure_2().use(closure_5.LinkingContext).options;
  closure_0 = options;
  let getStateFromPath;
  if (options != null) {
    getStateFromPath = options.getStateFromPath;
  }
  if (getStateFromPath > null) {
    getStateFromPath = closure_3.getStateFromPath;
  }
  closure_1 = getStateFromPath;
  let config;
  const useCallback = closure_2().useCallback;
  if (options != null) {
    config = options.config;
  }
  const items = [, ];
  items[0] = config;
  items[1] = getStateFromPath;
  return useCallback(() => { /* body not rendered: F8978 */ }, items);

};
}
