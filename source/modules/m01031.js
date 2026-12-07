module.exports = function f1033(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
        const obj = closure_9(undefined);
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
  closure_9 = function _getRequireWildcardCache() {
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
    let tmp4 = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap3 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_9 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp4 = weakMap1;
    }
    return tmp4;
  }

};
  closure_10 = function ExpoLink() {
  var arg0;

  const obj = { linkProps: arg0, children: null };
  const jsx = closure_2().jsx;
  const ZoomTransitionSourceContextProvider = closure_8.ZoomTransitionSourceContextProvider;
  const obj1 = {};
  const jsx2 = closure_2().jsx;
  HermesBuiltin.arraySpread(obj1, arg0);
  obj.children = jsx2(closure_11, obj1);
  return jsx(ZoomTransitionSourceContextProvider, obj);

};
  closure_11 = function ExpoLinkImpl() {
  var arg0;

  const isPreview = closure_6.useIsPreview();
  let children = arg0.children;
  const zoomHref = closure_7.useZoomHref(arg0);
  const Children = closure_3().default.Children;
  if (Children.count(arg0.children) > 1) {
    const Children2 = closure_3().default.Children;
    const toArrayResult = Children2.toArray(arg0.children);
    const found = toArrayResult.filter(() => {
  var arg0;

  const isValidElementResult = closure_3().isValidElement(arg0);
  let tmp2 = !isValidElementResult;
  if (isValidElementResult) {
    tmp2 = arg0.type !== closure_5.LinkPreview && arg0.type !== tmp3.LinkMenu;
    const tmp4 = arg0.type !== closure_5.LinkPreview && arg0.type !== tmp3.LinkMenu;
  }
  return tmp2;

});
    children = found.length >= 1 ? found[0] : arg0.children;
  }
  const obj = {};
  const jsx = closure_2().jsx;
  const BaseExpoRouterLink = closure_4.BaseExpoRouterLink;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.href = zoomHref;
  obj.children = children;
  return jsx(BaseExpoRouterLink, obj);

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "ExpoLink", obj);
  const _module = require(672);
  closure_4 = require(1032);
  const _module1 = require(1038);
  closure_5 = require(1040);
  closure_6 = require(878);
  closure_7 = require(1051);
  closure_8 = require(900);
}
