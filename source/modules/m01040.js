module.exports = function f1042(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
        const obj = closure_8(undefined);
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
  closure_9 = function LinkMenuAction() {
  var arg0;

  const id = closure_3().useId();
  const isPreview = closure_6.useIsPreview();
  return null;

};
  closure_11 = function LinkPreview() {
  var arg0;

  let children;
  let style;
  ({ children, style } = arg0);
  closure_3().use(closure_5.InternalLinkPreviewContext);
  const isPreview = closure_6.useIsPreview();
  return null;

};
  closure_12 = function LinkTrigger() {
  var arg0;

  const withAppleZoom = arg0.withAppleZoom;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ withAppleZoom: 0 }));
  const Children = closure_3().default.Children;
  if (Children.count(arraySpreadResult.children) <= 1) {
    if (closure_3().isValidElement(arraySpreadResult.children)) {
      const obj = {};
      const jsx = closure_2().jsx;
      const Slot = closure_4.Slot;
      HermesBuiltin.arraySpread(obj, arraySpreadResult);
      const jsxResult = jsx(Slot, obj);
      if (withAppleZoom) {
        const obj1 = { children: null };
        obj1.children = jsxResult;
        return closure_2().jsx(closure_7.LinkAppleZoom, obj1);
      } else {
        return jsxResult;
      }
    }
  }
  if (arraySpreadResult) {
    if (typeof arraySpreadResult === "object") {
      if ("onPress" in arraySpreadResult) {
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error = new Error("When using Link.Trigger in an asChild Link, you must pass a single child element that will emit onPress event.");
        throw error;
      }
    }
  }
  return arraySpreadResult.children;

};
  const obj = {};
  Object.defineProperty(obj, "LinkMenu", { get: function LinkMenu() {

  return closure_10;

}, set: undefined });
  Object.defineProperty(obj, "LinkMenuAction", { get: function LinkMenuAction() {

  return closure_9;

}, set: undefined });
  Object.defineProperty(obj, "LinkPreview", { get: function LinkPreview() {

  return closure_11;

}, set: undefined });
  Object.defineProperty(obj, "LinkTrigger", { get: function LinkTrigger() {

  return closure_12;

}, set: undefined });
  for (const key10027 in obj) {
    let tmp7 = key10027;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10027).get;
    let definePropertyResult1 = defineProperty(exports, key10027, obj1);
    continue;
  }
  const _module = require(885);
  closure_4 = require(1034);
  const _module1 = require(883);
  closure_5 = require(1039);
  const _module2 = require(976);
  const _module3 = require(1041);
  closure_6 = require(878);
  const _module4 = require(1046);
  closure_7 = require(1047);
  closure_10 = function LinkMenu() {
  var arg0;

  const id = closure_3().useId();
  const isPreview = closure_6.useIsPreview();
  return null;

};
}
