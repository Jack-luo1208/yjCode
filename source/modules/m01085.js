module.exports = function f1087(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  let value;
  const tmp2 = closure_0(closure_1[1]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_8(undefined);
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
  closure_4 = function _standardnavigation() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _standardnavigation() {

  return closure_0;

};
  return tmp;

};
  closure_8 = function _getRequireWildcardCache() {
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
    closure_8 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  const obj = { enumerable: true, get() {

  return closure_9;

} };
  Object.defineProperty(exports, "createStandardExperimentalStackNavigator", obj);
  closure_5 = require(867);
  closure_6 = require(626);
  closure_7 = require(1086);
  closure_9 = closure_4().createStandardNavigator(function ExperimentalStackNavigatorContent() {
  var arg0;

  let emitter;
  let isPreloaded;
  let isRemovalPrevented;
  let pop;
  let removeRoutes;
  const state = arg0.state;
  closure_0 = state;
  const descriptors = arg0.descriptors;
  closure_1 = descriptors;
  const subscribePopToTopOnParentTabPress = arg0.subscribePopToTopOnParentTabPress;
  closure_2 = subscribePopToTopOnParentTabPress;
  closure_3 = undefined;
  ({ emitter, isPreloaded, isRemovalPrevented, pop, removeRoutes } = arg0);
  const compositionRegistry = closure_5.useCompositionRegistry();
  const registry = compositionRegistry.registry;
  closure_3 = registry;
  const contextValue = compositionRegistry.contextValue;
  const items = [, , ];
  items[0] = descriptors;
  items[1] = registry;
  items[2] = state;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9775 */ }, items);
  const clearGuardedRoutes = closure_6.useClearGuardedRoutes(removeRoutes);
  const items1 = [];
  items1[0] = subscribePopToTopOnParentTabPress;
  const obj = closure_3();
  const effect = obj.useEffect(() => {

  return closure_2();

}, items1);
  const obj1 = { value: contextValue, children: null };
  const jsx = closure_2().jsx;
  const CompositionContext = closure_5.CompositionContext;
  const obj4 = { state, emit: emitter.emit, isPreloaded, isRemovalPrevented, pop, descriptors: memo };
  obj1.children = closure_2().jsx(closure_7.ExperimentalStackView, obj4);
  return jsx(CompositionContext, obj1);

});
}
