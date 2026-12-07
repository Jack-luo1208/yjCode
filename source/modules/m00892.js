module.exports = function f894(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  try {
  } catch (e) {
    const tmp3 = closure_0(closure_1[0]);
    closure_129_0 = tmp3;
    closure_2 = function _react() {

  return closure_0;

};
    return tmp3;
  }

};
  closure_5 = function convertIconColorPropToObject() { /* body not rendered: F6200 */ };
  closure_6 = function useAwaitedScreensIcon() {
  var arg0;

  let tmp4;
  closure_129_0 = arg0;
  let src;
  if (arg0) {
    if (typeof arg0 === "object") {
      if ("src" in arg0) {
        src = arg0.src;
      }
    }
  }
  closure_129_1 = src;
  let renderingMode;
  if (arg0) {
    if (typeof arg0 === "object") {
      if ("renderingMode" in arg0) {
        renderingMode = arg0.renderingMode;
      }
    }
  }
  closure_129_2 = renderingMode;
  const state = closure_2().useState(undefined);
  [tmp4, ] = state;
  const items = [];
  items[0] = src;
  const effect = closure_2().useEffect(function() {

  (function loadIcon() {

  return BUILTIN_58(function anon_0_loadIcon() { /* body not rendered: F11153 */ }, this, arguments);

})();

}, items);
  const items1 = [, , ];
  items1[0] = tmp4;
  items1[1] = arg0;
  items1[2] = renderingMode;
  return closure_2().useMemo(() => {

  let tmp2 = closure_0;
  let tmp3 = !closure_0;
  if (closure_0) {
    let tmp4 = "src" in tmp2;
    if (tmp4) {
      tmp4 = tmp2.src instanceof Promise;
    }
    tmp3 = !tmp4;
  }
  if (!tmp3) {
    tmp2 = closure_3;
  }
  if (tmp2) {
    if (closure_2) {
      if ("src" in tmp2) {
        const obj = {};
        HermesBuiltin.arraySpread(obj, tmp2);
        obj.renderingMode = tmp6;
        return obj;
      }
    }
  }
  return tmp2;

}, items1);

};
  closure_7 = function convertComponentSrcToImageSource() {
  var arg0;

  let obj4;
  const obj = closure_3;
  const tmp = closure_4;
  if (closure_3.isChildOfType(arg0, closure_4.NativeTabsTriggerVectorIcon)) {
    const props2 = arg0.props;
    const obj1 = { src: null };
    const family = props2.family;
    obj1.src = family.getImageSource(props2.name, 24, "white");
    obj4 = obj1;
  } else if (obj.isChildOfType(arg0, tmp.NativeTabsTriggerPromiseIcon)) {
    obj4 = { src: null };
    const props = arg0.props;
    obj4.src = props.loader();
  } else {
    const _console = console;
    console.warn("Only VectorIcon is supported as a React element in Icon.src");
  }
  return obj4;

};
  const obj = {};
  Object.defineProperty(obj, "convertComponentSrcToImageSource", { get: function convertComponentSrcToImageSource() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "convertIconColorPropToObject", { get: function convertIconColorPropToObject() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "useAwaitedScreensIcon", { get: function useAwaitedScreensIcon() {

  return closure_6;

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
  closure_3 = require(883);
  closure_4 = require(884);
}
