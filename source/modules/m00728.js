module.exports = function f730(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_5(undefined);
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
  closure_5 = function _getRequireWildcardCache() {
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
    closure_5 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_6 = function useNavigationCache() {
  var arg0;

  let emitter;
  let navigation;
  let routeNames;
  let routes;
  ({ routes, routeNames, navigation } = arg0);
  closure_0 = navigation;
  const setOptions = arg0.setOptions;
  closure_1 = setOptions;
  ({ router: closure_2, emitter } = arg0);
  closure_3 = emitter;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  const items = [, , ];
  items[0] = navigation;
  items[1] = setOptions;
  items[2] = emitter;
  const obj = closure_2();
  const memo = obj.useMemo(function() { /* body not rendered: F8926 */ }, items);
  closure_4 = memo;
  const items1 = [];
  HermesBuiltin.applyArguments(routeNames, HermesBuiltin.applyArguments(routes.map(function() { /* body not rendered: F8927 */ }), 0));
  closure_5 = new Set(items1.flatMap(function() { /* body not rendered: F8928 */ }));
  const set = new Set(items1.flatMap(function() { /* body not rendered: F8928 */ }));
  const entries = Object.entries(memo.current);
  memo.current = fromEntries(entries.filter(function() {
  var arg0;

  let tmp2;
  try {
  } catch (e) {
    [tmp2] = arg0;
    return closure_5.has(tmp2);
  }

}));
  closure_6 = function createNavigation() { /* body not rendered: F8930 */ };
  return () => { /* body not rendered: F8931 */ };

};
  const obj = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "useNavigationCache", obj);
  closure_3 = require(639);
  closure_4 = require(709);
}
