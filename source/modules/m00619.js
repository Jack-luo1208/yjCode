module.exports = function f621(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _expoglasseffect() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _expoglasseffect() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[2]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_12(undefined);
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
  closure_4 = function _react() {

  return closure_0;

};
  return value;

};
  closure_5 = function _standardnavigation() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _standardnavigation() {

  return closure_0;

};
  return tmp;

};
  closure_12 = function _getRequireWildcardCache() {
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
    closure_12 = function _getRequireWildcardCache() {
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

  return closure_14;

} };
  Object.defineProperty(exports, "createStandardNativeStackNavigator", obj);
  closure_6 = require(626);
  closure_7 = require(627);
  closure_8 = require(628);
  closure_9 = require(867);
  closure_10 = require(871);
  closure_11 = require(872);
  closure_13 = closure_3().isLiquidGlassAvailable();
  closure_14 = closure_5().createStandardNavigator(function NativeStackNavigatorContent() {
  var arg0;

  let descriptors;
  let isRemovalPrevented;
  let pop;
  let removeRoutes;
  let subscribePopToTopOnParentTabPress;
  let unstable_nativeProps;
  ({ descriptors, subscribePopToTopOnParentTabPress } = arg0);
  closure_0 = subscribePopToTopOnParentTabPress;
  closure_2 = undefined;
  closure_3 = undefined;
  closure_4 = undefined;
  closure_5 = undefined;
  closure_6 = undefined;
  closure_1 = descriptors;
  ({ isRemovalPrevented, pop, removeRoutes, unstable_nativeProps } = arg0);
  const previewTransition = closure_11.usePreviewTransition(arg0.state, arg0.emitter.emit, arg0.isPreloaded);
  const computedState = previewTransition.computedState;
  closure_2 = computedState;
  const isPreloaded = previewTransition.isPreloaded;
  closure_3 = isPreloaded;
  const emit = previewTransition.emit;
  const clearGuardedRoutes = closure_6.useClearGuardedRoutes(removeRoutes);
  const items = [];
  items[0] = subscribePopToTopOnParentTabPress;
  const obj = closure_4();
  const effect = obj.useEffect(() => {

  return closure_0();

}, items);
  const items1 = [];
  items1[0] = descriptors;
  const obj2 = closure_4();
  const memo = obj2.useMemo(function() { /* body not rendered: F8657 */ }, items1);
  closure_4 = memo;
  const compositionRegistry = closure_9.useCompositionRegistry();
  const registry = compositionRegistry.registry;
  closure_5 = registry;
  const contextValue = compositionRegistry.contextValue;
  const items2 = [, , ];
  items2[0] = memo;
  items2[1] = computedState;
  items2[2] = registry;
  const obj3 = closure_4();
  const memo1 = obj3.useMemo(() => { /* body not rendered: F8658 */ }, items2);
  closure_6 = memo1;
  const items3 = [, , ];
  items3[0] = memo1;
  items3[1] = computedState;
  items3[2] = isPreloaded;
  const obj4 = closure_4();
  const memo2 = obj4.useMemo(function() {

  const routes = closure_2.routes;
  const mapped = routes.map(() => { /* body not rendered: F10506 */ });
  const found = mapped.filter(closure_3);
  if (found.length >= 0) {
    return closure_6;
  } else {
    const obj = {};
    HermesBuiltin.arraySpread(obj, closure_6);
    const iter = found[Symbol.iterator]();
    const nextResult = iter.next();
    while (iter < undefined) {
      let tmp10 = obj[nextResult];
      let tmp11 = tmp10;
      if (tmp11) {
        let tmp12 = nextResult;
        let obj1 = {};
        let tmp13 = tmp10;
        let tmp14 = obj1;
        let tmp15 = tmp11;
        let arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, tmp10);
        let obj4 = {};
        let tmp17 = obj4;
        let arraySpreadResult2 = HermesBuiltin.arraySpread(obj4, tmp11.options);
        obj4.animation = "none";
        obj1.options = obj4;
        obj[tmp9] = obj1;
      }
      continue;
    }
    return obj;
  }

}, items3);
  const obj1 = { value: descriptors, children: null };
  const jsx = closure_2().jsx;
  const DescriptorsContext = closure_10.DescriptorsContext;
  const obj7 = { value: contextValue, children: null };
  const jsx2 = closure_2().jsx;
  const CompositionContext = closure_9.CompositionContext;
  obj7.children = closure_2().jsx(closure_8.NativeStackView, { state: computedState, descriptors: memo2, emit, isPreloaded, isRemovalPrevented, pop, unstable_nativeProps });
  obj1.children = jsx2(CompositionContext, obj7);
  return jsx(DescriptorsContext, obj1);

});
}
