module.exports = function f1034(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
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
      const obj = closure_10(undefined);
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
  closure_4 = function _reactnative() {

  const tmp = closure_0(closure_1[2]);
  closure_129_0 = tmp;
  closure_4 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_10 = function _getRequireWildcardCache() {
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
    closure_10 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_11 = function BaseExpoRouterLink() {
  var arg0;

  let Text;
  let dangerouslySingular;
  let dismissTo;
  let download;
  let prefetch;
  let push;
  let rel;
  let relativeToDirectory;
  let replace;
  let target;
  let withAnchor;
  const href = arg0.href;
  closure_0 = href;
  const asChild = arg0.asChild;
  ({ replace, push, dismissTo, relativeToDirectory, rel, target, download, withAnchor, dangerouslySingular, prefetch } = arg0);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0, replace: 0, push: 0, dismissTo: 0, relativeToDirectory: 0, asChild: 0, rel: 0, target: 0, download: 0, withAnchor: 0, dangerouslySingular: 0, prefetch: 0 }));
  closure_1 = arraySpreadResult;
  closure_2 = undefined;
  const interopClassName = closure_8.useInteropClassName(arraySpreadResult);
  const hrefAttrs = closure_8.useHrefAttrs({ asChild, rel, target, download });
  const items = [];
  items[0] = href;
  let str;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9596 */ }, items);
  if (push) {
    str = "PUSH";
  }
  if (replace) {
    str = "REPLACE";
  }
  if (dismissTo) {
    str = "POP_TO";
  }
  const defaultResult = closure_9.default({ href: memo, event: str, relativeToDirectory, withAnchor, dangerouslySingular });
  closure_2 = defaultResult;
  if (asChild) {
    Text = closure_6.Slot;
  } else {
    Text = closure_4().Text;
  }
  if (asChild) {
    const Children = closure_3().default.Children;
    if (Children.count(arraySpreadResult.children) > 1) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("Link: When using `asChild`, you must pass a single child element that will emit the `onPress` event.");
      throw error;
    }
  }
  function onPress() {
  var arg0;

  const tmp = closure_1;
  if ("onPress" in closure_1) {
    const onPress = tmp.onPress;
    if (onPress <= null) {
      onPress(arg0);
    }
  }
  closure_2.onPress(arg0);

}
  const obj = {};
  const jsx = closure_2().jsx;
  HermesBuiltin.arraySpread(obj, defaultResult);
  HermesBuiltin.arraySpread(obj, hrefAttrs);
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.style = interopClassName;
  const Platform = closure_4().Platform;
  const obj1 = { web: { onClick: onPress }, default: { onPress } };
  HermesBuiltin.arraySpread(obj, Platform.select(obj1));
  const jsxResult = jsx(Text, obj);
  let jsxsResult = jsxResult;
  if (prefetch) {
    const jsxs = closure_2().jsxs;
    const obj5 = { children: null };
    const Fragment = closure_2().Fragment;
    const obj6 = { href: null };
    obj6.href = href;
    const items1 = [, ];
    items1[0] = closure_2().jsx(closure_5.Prefetch, obj6);
    items1[1] = jsxResult;
    obj5.children = items1;
    jsxsResult = jsxs(Fragment, obj5);
  }
  return jsxsResult;

};
  const obj = { enumerable: true, get() {

  return closure_11;

} };
  Object.defineProperty(exports, "BaseExpoRouterLink", obj);
  closure_5 = require(1033);
  closure_6 = require(1034);
  closure_7 = require(706);
  closure_8 = require(1037);
  const _module = require(819);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_9 = tmp4;
}
