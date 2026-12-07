module.exports = function f723(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  let tmp2;
  let tmp4;
  try {
    tmp2 = closure_0;
    tmp4 = closure_1[1];
  } catch (e) {
    let value;
    const tmp2Result = tmp2(tmp4);
    if (!tmp2Result) {
      if (tmp2Result < null) {
        const obj = closure_11(undefined);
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
    closure_3 = function _react() {

  return closure_0;

};
    return value;
  }

};
  closure_11 = function _getRequireWildcardCache() {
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
    let tmp3 = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap3 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_11 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp3 = weakMap1;
    }
    return tmp3;
  }

};
  closure_12 = function useDescriptors() {
  var arg0;

  let addListener;
  let navigation;
  let routeNames;
  let router;
  let state;
  let tmp2;
  const routes = arg0.routes;
  closure_0 = routes;
  ({ screens: closure_1, activityEnabled: closure_2, activityDefaultThreshold: closure_3, navigation } = arg0);
  closure_4 = navigation;
  ({ screenOptions: closure_5, screenLayout: closure_6, state, addListener } = arg0);
  closure_7 = addListener;
  const emitter = arg0.emitter;
  closure_8 = emitter;
  closure_9 = undefined;
  closure_10 = undefined;
  closure_11 = undefined;
  closure_12 = undefined;
  closure_13 = undefined;
  closure_14 = undefined;
  closure_15 = undefined;
  closure_16 = undefined;
  closure_17 = undefined;
  closure_18 = undefined;
  closure_19 = undefined;
  ({ routeNames, router } = arg0);
  closure_9 = closure_3().use(closure_8.ThemeContext);
  const obj = closure_3();
  const state1 = obj.useState({});
  [, tmp2] = state1;
  const useResult = closure_3().use(closure_5.NavigationBuilderContext);
  const handleAction = useResult.handleAction;
  closure_12 = handleAction;
  const resetNavigator = useResult.resetNavigator;
  closure_13 = resetNavigator;
  const items = [, , , ];
  items[0] = navigation;
  items[1] = handleAction;
  items[2] = resetNavigator;
  items[3] = addListener;
  const obj2 = closure_3();
  closure_14 = obj2.useMemo(function() {

  return { navigation: closure_4, handleAction: closure_12, resetNavigator: closure_13, addListener: closure_7 };

}, items);
  closure_15 = closure_9.useNavigationCache({ routes, routeNames, navigation, setOptions: tmp2, router, emitter });
  const routeCache = closure_10.useRouteCache(routes);
  const items1 = [];
  items1[0] = emitter;
  const obj3 = closure_3();
  closure_16 = obj3.useCallback(function() {
  var arg0, arg1, arg2;

  try {
  } catch (e) {
    const obj = { type: null, target: null, data: null };
    obj.type = arg1;
    obj.target = arg0;
    const obj1 = { action: null };
    obj1.action = arg2;
    obj.data = obj1;
    return closure_8.emit(obj);
  }

}, items1);
  closure_17 = function getOptions() { /* body not rendered: F8898 */ };
  closure_18 = function render() { /* body not rendered: F8899 */ };
  const reduced = routeCache.reduce(function() { /* body not rendered: F8900 */ }, {});
  closure_19 = reduced;
  return { describe() {
  var arg0;

  if (arg0.key < undefined) {
    const tmp12 = closure_19[arg0.key];
    if (tmp12) {
      return tmp12;
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("Couldn't find a route with the key " + arg0.key + ".");
      throw error;
    }
  } else {
    const tmp17 = closure_1[arg0.name];
    if (tmp17) {
      let found;
      const obj1 = { key: null, name: null };
      ({ name: obj3.key, name: obj3.name } = arg0);
      const tmp3 = closure_15(obj1, false);
      const obj6 = { route: null, navigation: null, options: null, render: null, routeSource: null };
      obj6.route = arg0;
      obj6.navigation = tmp3;
      if (typeof closure_17 !== "function") {
        const merged = Object.assign();
      }
      closure_0 = arg0;
      closure_1 = tmp3;
      const items = [, , ];
      items[0] = closure_5;
      const props = tmp5.props;
      if (tmp16[arg0.name].options) {
        const options = tmp5.options;
        const _Boolean = Boolean;
        found = options.filter(Boolean);
      } else {
        found = [];
      }
      const obj7 = {};
      const applyArgumentsResult = HermesBuiltin.applyArguments(found, 1);
      items[applyArgumentsResult] = props.options;
      items[applyArgumentsResult + 1] = obj7;
      obj6.options = items.reduce(() => { /* body not rendered: F10626 */ }, {});
      obj6.render = function render() { /* body not rendered: F10631 */ };
      obj6.routeSource = tmp17.props.routeSource;
      return obj6;
    } else {
      const obj = { route: null, navigation: null, options: null, render: null };
      obj.route = arg0;
      const obj8 = { key: null, name: null };
      ({ name: obj2.key, name: obj2.name } = arg0);
      obj.navigation = closure_15(obj8, false);
      obj.options = {};
      obj.render = function render() { /* body not rendered: F10630 */ };
      return obj;
    }
  }

}, descriptors: reduced };

};
  const obj = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "useDescriptors", obj);
  closure_4 = require(722);
  closure_5 = require(716);
  closure_6 = require(678);
  closure_7 = require(723);
  closure_8 = require(680);
  closure_9 = require(728);
  closure_10 = require(662);
}
