module.exports = function f397(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj3;
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const obj1 = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "__INTERNAL_VIEW_CONFIG", obj1);
  const _module = require(59);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj6 = {};
    closure_129_1 = obj6;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10388 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj6.default = _module;
    obj3 = obj6;
  } else {
    obj3 = _module;
  }
  const _module1 = require(67);
  closure_0 = { uiViewClassName: "AndroidHorizontalScrollView", bubblingEventTypes: {}, directEventTypes: {}, validAttributes: { decelerationRate: true, disableIntervalMomentum: true, maintainVisibleContentPosition: true, endFillColor: _module1.colorAttribute, fadingEdgeLength: true, nestedScrollEnabled: true, overScrollMode: true, pagingEnabled: true, persistentScrollbar: true, horizontal: true, scrollEnabled: true, scrollEventThrottle: true, scrollPerfTag: true, sendMomentumEvents: true, showsHorizontalScrollIndicator: true, snapToAlignment: true, snapToEnd: true, snapToInterval: true, snapToStart: true, snapToOffsets: true, contentOffset: true, borderBottomLeftRadius: true, borderBottomRightRadius: true, borderRadius: true, borderStyle: true, borderRightColor: _module1.colorAttribute, borderColor: _module1.colorAttribute, borderBottomColor: _module1.colorAttribute, borderTopLeftRadius: true, borderTopColor: _module1.colorAttribute, removeClippedSubviews: true, borderTopRightRadius: true, borderLeftColor: _module1.colorAttribute, pointerEvents: true, scrollsChildToFocus: true } };
  const obj7 = { uiViewClassName: "AndroidHorizontalScrollView", bubblingEventTypes: {}, directEventTypes: {}, validAttributes: { decelerationRate: true, disableIntervalMomentum: true, maintainVisibleContentPosition: true, endFillColor: _module1.colorAttribute, fadingEdgeLength: true, nestedScrollEnabled: true, overScrollMode: true, pagingEnabled: true, persistentScrollbar: true, horizontal: true, scrollEnabled: true, scrollEventThrottle: true, scrollPerfTag: true, sendMomentumEvents: true, showsHorizontalScrollIndicator: true, snapToAlignment: true, snapToEnd: true, snapToInterval: true, snapToStart: true, snapToOffsets: true, contentOffset: true, borderBottomLeftRadius: true, borderBottomRightRadius: true, borderRadius: true, borderStyle: true, borderRightColor: _module1.colorAttribute, borderColor: _module1.colorAttribute, borderBottomColor: _module1.colorAttribute, borderTopLeftRadius: true, borderTopColor: _module1.colorAttribute, removeClippedSubviews: true, borderTopRightRadius: true, borderLeftColor: _module1.colorAttribute, pointerEvents: true, scrollsChildToFocus: true } };
  closure_1 = obj3.get("AndroidHorizontalScrollView", () => {

  return closure_0;

});
}
