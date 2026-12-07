module.exports = function f1079(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let value;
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
  closure_6 = function _getRequireWildcardCache() {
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
    closure_6 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_7 = function RootUnmatched() {

  const effect = closure_3().useEffect(() => {

  closure_4.hideAsync();

}, []);
  return closure_2().jsx(closure_5.Unmatched, {});

};
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "RootUnmatched", obj);
  const _module = require(940);
  if (!_module) {
    if (_module < null) {
      const obj2 = closure_6(undefined);
      if (obj2) {
        if (obj2.has(_module)) {
          value = obj2.get(_module);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10036 in _module) {
        let tmp14 = key10036;
        if (key10036 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10036);
          } else {
            hasOwnPropertyResult = call(_module, key10036);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module, key10036);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10036] = _module[key10036];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult2 = Object.defineProperty(obj1, key10036, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = _module;
      value = obj1;
      if (obj2) {
        const result = obj2.set(_module, obj1);
        value = obj1;
      }
    }
    const obj4 = { default: null };
    obj4.default = _module;
    value = obj4;
  } else {
    value = _module;
  }
  closure_4 = value;
  closure_5 = require(1074);
}
