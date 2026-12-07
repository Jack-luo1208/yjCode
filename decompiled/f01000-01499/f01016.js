function f1016(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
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
  closure_5 = require(dependencyMap[3]);
  closure_6 = require(dependencyMap[4]);
  closure_7 = require(dependencyMap[5]);
  closure_8 = require(dependencyMap[6]);
  closure_9 = require(dependencyMap[7]);
  closure_10 = require(dependencyMap[8]);
  closure_11 = require(dependencyMap[9]);
  closure_12 = require(dependencyMap[10]);
  closure_13 = require(dependencyMap[11]);
  closure_14 = require(dependencyMap[12]);
  closure_15 = require(dependencyMap[13]);
  closure_16 = require(dependencyMap[14]);
  closure_17 = require(dependencyMap[15]);
  closure_18 = require(dependencyMap[16]);
  closure_19 = require(dependencyMap[17]);
  closure_20 = require(dependencyMap[18]);
  closure_21 = require(dependencyMap[19]);
  closure_22 = require(dependencyMap[20]);
  const _module = require(dependencyMap[21]);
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
