function f399(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let obj3;
  const obj = { enumerable: true, get() { /* body not rendered: F4078 */ } };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4079 */ } };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(dependencyMap[0]);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj8 = {};
    closure_129_1 = obj8;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(() => { /* body not rendered: F8355 */ });
    }
    obj8.default = _module;
    obj3 = obj8;
  } else {
    obj3 = _module;
  }
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  const _module3 = require(dependencyMap[3]);
  const obj9 = { uiViewClassName: "RCTScrollView", bubblingEventTypes: {}, directEventTypes: { topMomentumScrollBegin: { registrationName: "onMomentumScrollBegin" }, topMomentumScrollEnd: { registrationName: "onMomentumScrollEnd" }, topScroll: { registrationName: "onScroll" }, topScrollBeginDrag: { registrationName: "onScrollBeginDrag" }, topScrollEndDrag: { registrationName: "onScrollEndDrag" } }, validAttributes: null };
  const obj10 = { contentOffset: null, decelerationRate: true, disableIntervalMomentum: true, maintainVisibleContentPosition: true, pagingEnabled: true, scrollEnabled: true, showsVerticalScrollIndicator: true, snapToAlignment: true, snapToEnd: true, snapToInterval: true, snapToOffsets: true, snapToStart: true, borderBottomLeftRadius: true, borderBottomRightRadius: true, sendMomentumEvents: true, borderRadius: true, nestedScrollEnabled: true, scrollEventThrottle: true, borderStyle: true, borderRightColor: null, borderColor: null, borderBottomColor: null, persistentScrollbar: true, horizontal: true, endFillColor: null, fadingEdgeLength: true, overScrollMode: true, borderTopLeftRadius: true, scrollPerfTag: true, borderTopColor: null, removeClippedSubviews: true, borderTopRightRadius: true, borderLeftColor: null, pointerEvents: true, isInvertedVirtualizedList: true, scrollsChildToFocus: true };
  obj10.contentOffset = { diff: require(dependencyMap[4]).default };
  ({ colorAttribute: obj6.borderRightColor, colorAttribute: obj6.borderColor, colorAttribute: obj6.borderBottomColor, colorAttribute: obj6.endFillColor, colorAttribute: obj6.borderTopColor, colorAttribute: obj6.borderLeftColor } = _module3);
  obj9.validAttributes = obj10;
  closure_0 = obj9;
  const obj11 = { diff: require(dependencyMap[4]).default };
  closure_1 = obj3.get("RCTScrollView", () => { /* body not rendered: F4080 */ });
}
