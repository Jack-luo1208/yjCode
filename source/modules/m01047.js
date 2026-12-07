module.exports = function f1049(global, require, importDefault, importAll, module, exports, dependencyMap) {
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

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_8 = function LinkAppleZoom() {
  var arg0;

  const result = closure_6.isZoomTransitionEnabled();
  const jsx = closure_2().jsx;
  if (result) {
    const obj1 = {};
    HermesBuiltin.arraySpread(obj1, arg0);
    return jsx(closure_9, obj1);
  } else {
    const obj = {};
    const Slot = closure_4.Slot;
    HermesBuiltin.arraySpread(obj, arg0);
    return jsx(Slot, obj);
  }

};
  closure_9 = function LinkAppleZoomImpl() {
  var arg0;

  const children = arg0.children;
  const alignmentRect = arg0.alignmentRect;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ children: 0, alignmentRect: 0 }));
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  const useResult = closure_3().use(closure_7.ZoomTransitionSourceContext);
  if (useResult) {
    const addSource = useResult.addSource;
    closure_129_0 = addSource;
    const removeSource = useResult.removeSource;
    closure_129_1 = removeSource;
    const identifier = useResult.identifier;
    const items = [, ];
    items[0] = addSource;
    items[1] = removeSource;
    const effect = closure_3().useEffect(() => {

  closure_0();
  return closure_1;

}, items);
    const Children = closure_3().Children;
    const tmp10 = Children.count(children) > 1;
    const items1 = [];
    items1[0] = tmp10;
    const effect1 = closure_3().useEffect(() => { /* body not rendered: F9660 */ }, items1);
    if (tmp10) {
      return null;
    } else {
      const obj = { identifier: null, alignment: null, animateAspectRatioChange: true, children: null };
      obj.identifier = identifier;
      obj.alignment = alignmentRect;
      const jsx = closure_2().jsx;
      const LinkZoomTransitionSource = closure_5.LinkZoomTransitionSource;
      const obj1 = {};
      const jsx2 = closure_2().jsx;
      const Slot = closure_4.Slot;
      HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      obj1.children = children;
      obj.children = jsx2(Slot, obj1);
      return jsx(LinkZoomTransitionSource, obj);
    }
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("[expo-router] Link.ZoomTransitionSource must be used within a Link");
    throw error;
  }

};
  const obj = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "LinkAppleZoom", obj);
  closure_4 = require(1034);
  closure_5 = require(1046);
  closure_6 = require(899);
  closure_7 = require(1048);
}
