module.exports = function f1179(global, require, importDefault, importAll, module, exports, dependencyMap) {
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
  closure_3 = function _expo() {

  const tmp = closure_0(closure_1[1]);
  closure_129_0 = tmp;
  closure_3 = function _expo() {

  return closure_0;

};
  return tmp;

};
  closure_4 = function _react() {

  const tmp = closure_8(closure_0(closure_1[2]));
  closure_129_0 = tmp;
  closure_4 = function _react() {

  return closure_0;

};
  return tmp;

};
  closure_5 = function _reactnative() {

  const tmp = closure_0(closure_1[3]);
  closure_129_0 = tmp;
  closure_5 = function _reactnative() {

  return closure_0;

};
  return tmp;

};
  closure_7 = function _getRequireWildcardCache() {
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
    closure_7 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  function _interop_require_wildcard() {
  var arg0, arg1;

  try {
    const tmp2 = arg0;
    if (tmp2) {
      if (arg0.__esModule) {
        return arg0;
      }
    }
  } catch (e) {
    if (arg0 < null) {
      const obj = closure_7(undefined);
      if (obj) {
        if (obj.has(arg0)) {
          return obj.get(arg0);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10016 in arg0) {
        let tmp12 = key10016;
        if (key10016 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10016);
          } else {
            hasOwnPropertyResult = call(arg0, key10016);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(arg0, key10016);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10016] = arg0[key10016];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult = Object.defineProperty(obj1, key10016, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = arg0;
      if (obj) {
        const result = obj.set(arg0, obj1);
      }
      return obj1;
    }
    const obj3 = { default: null };
    obj3.default = arg0;
    return obj3;
  }

}
  closure_8 = _interop_require_wildcard;
  closure_9 = function convertError() { /* body not rendered: F7565 */ };
  closure_10 = function renderRootComponent() {
  var arg0;

  closure_0 = arg0;
  const timerId = setTimeout(() => {

  const _internal_preventAutoHideAsync = closure_6._internal_preventAutoHideAsync;
  if (_internal_preventAutoHideAsync <= null) {
    const result = _internal_preventAutoHideAsync();
  }

});
  const obj = closure_4();
  obj.startTransition(() => { /* body not rendered: F10036 */ });

};
  const obj = { enumerable: true, get() {

  return closure_10;

} };
  Object.defineProperty(exports, "renderRootComponent", obj);
  closure_6 = _interop_require_wildcard(require(940));
}
