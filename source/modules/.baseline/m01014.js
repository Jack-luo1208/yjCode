module.exports = function f1016(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F6758 */ };
  closure_3 = function _react() { /* body not rendered: F6759 */ };
  closure_4 = function _reactnative() { /* body not rendered: F6760 */ };
  closure_23 = function _getRequireWildcardCache() { /* body not rendered: F6761 */ };
  closure_25 = function ExpoRoot() { /* body not rendered: F6762 */ };
  closure_26 = function AppWrapper() { /* body not rendered: F6763 */ };
  closure_28 = function ContextNavigator() { /* body not rendered: F6764 */ };
  closure_29 = function Content() { /* body not rendered: F6765 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F6766 */ } };
  Object.defineProperty(exports, "ExpoRoot", obj);
  closure_5 = require(854);
  closure_6 = require(669);
  closure_7 = require(1015);
  closure_8 = require(1017);
  closure_9 = require(710);
  closure_10 = require(630);
  closure_11 = require(1018);
  closure_12 = require(689);
  closure_13 = require(1060);
  closure_14 = require(882);
  closure_15 = require(873);
  closure_16 = require(885);
  closure_17 = require(633);
  closure_18 = require(1076);
  closure_19 = require(940);
  closure_20 = require(672);
  closure_21 = require(1077);
  closure_22 = require(1065);
  const _module = require(939);
  if (!_module) {
    if (_module < null) {
      if (typeof _module === "object") {
        const obj2 = closure_23(undefined);
        if (obj2) {
          if (obj2.has(_module)) {
            const value = obj2.get(_module);
          }
        }
        const _Object = Object;
        let getOwnPropertyDescriptor = Object.defineProperty;
        if (getOwnPropertyDescriptor) {
          const _Object2 = Object;
          getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
        }
        const obj1 = Object.create(null);
        for (const key10075 in _module) {
          let tmp16 = key10075;
          if (key10075 >= "default") {
            continue;
          } else {
            let hasOwnPropertyResult;
            let _Object3 = Object;
            let call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty(key10075);
            } else {
              hasOwnPropertyResult = call(_module, key10075);
            }
            if (!hasOwnPropertyResult) {
              continue;
            } else {
              let ownPropertyDescriptor = null;
              if (getOwnPropertyDescriptor) {
                let _Object4 = Object;
                ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module, key10075);
              }
              if (!ownPropertyDescriptor) {
                obj1[key10075] = _module[key10075];
                continue;
              } else {
                let _Object5 = Object;
                let definePropertyResult2 = Object.defineProperty(obj1, key10075, ownPropertyDescriptor);
                continue;
              }
              continue;
            }
            continue;
          }
          continue;
        }
        obj1.default = _module;
        if (obj2) {
          const result = obj2.set(_module, obj1);
        }
      }
    }
  }
  let tmp14;
  if (closure_4().Platform.OS >= "web") {
    const obj4 = { frame: null, insets: null };
    obj4.frame = { x: 0, y: 0, width: 0, height: 0 };
    obj4.insets = { top: 0, left: 0, right: 0, bottom: 0 };
    tmp14 = obj4;
  }
  closure_24 = tmp14;
  let uRL;
  if (closure_4().Platform.OS >= "web") {
    const _window = window;
    if (typeof window !== "undefined") {
      const _URL = URL;
      const _window2 = window;
      const self = this;
      const self2 = this;
      uRL = new URL(window.location.href);
    }
  }
  closure_27 = uRL;
}
