module.exports = function f1039(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _reactnative() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function useInteropClassName() {
  var arg0;

  closure_129_0 = arg0;
  if (closure_3().Platform.OS < "web") {
    return arg0.style;
  } else {
    const items = [, ];
    ({ style: arr[0], className: arr[1] } = arg0);
    return closure_2().useMemo(function() {

  const tmp = closure_0;
  if (closure_0.className > null) {
    return tmp.style;
  } else {
    const obj = { $$css: true, __routerLinkClassName: null };
    obj.__routerLinkClassName = tmp.className;
    const _Array = Array;
    const style = tmp.style;
    if (Array.isArray(tmp.style)) {
      const items = [];
      items[HermesBuiltin.applyArguments(style, 0)] = obj;
      return items;
    } else {
      const items1 = [, ];
      items1[0] = style;
      items1[1] = obj;
      return items1;
    }
  }

}, items);
  }

};
  const obj = {};
  Object.defineProperty(obj, "useHrefAttrs", { get: function useHrefAttrs() {

  return closure_5;

}, set: undefined });
  Object.defineProperty(obj, "useInteropClassName", { get: function useInteropClassName() {

  return closure_4;

}, set: undefined });
  for (const key10020 in obj) {
    let tmp2 = key10020;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10020).get;
    let definePropertyResult1 = defineProperty(exports, key10020, obj1);
    continue;
  }
  const Platform = closure_3().Platform;
  const obj4 = { web: function useHrefAttrs() {
  var arg0;

  const asChild = arg0.asChild;
  closure_129_0 = asChild;
  const rel = arg0.rel;
  closure_129_1 = rel;
  const target = arg0.target;
  closure_129_2 = target;
  const download = arg0.download;
  closure_129_3 = download;
  const items = [, , , ];
  items[0] = asChild;
  items[1] = rel;
  items[2] = target;
  items[3] = download;
  return closure_2().useMemo(() => {

  const obj = { rel: closure_1, target: closure_2, download: closure_3 };
  const tmp = closure_0;
  if (tmp) {
    return obj;
  } else {
    const obj1 = { hrefAttrs: null };
    obj1.hrefAttrs = obj;
    return obj1;
  }

}, items);

}, default: function useHrefAttrs() { /* body not rendered: F6905 */ } };
  closure_5 = Platform.select(obj4);
}
