module.exports = function f939(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let value;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() { /* body not rendered: F6431 */ };
  closure_3 = function _react() { /* body not rendered: F6432 */ };
  closure_5 = function _getRequireWildcardCache() { /* body not rendered: F6433 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F6434 */ } };
  Object.defineProperty(exports, "Try", obj);
  const _module = require(938);
  const _module1 = require(939);
  if (!_module1) {
    if (_module1 < null) {
      const obj2 = closure_5(undefined);
      if (obj2) {
        if (obj2.has(_module1)) {
          value = obj2.get(_module1);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10037 in _module1) {
        let tmp15 = key10037;
        if (key10037 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10037);
          } else {
            hasOwnPropertyResult = call(_module1, key10037);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(_module1, key10037);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10037] = _module1[key10037];
              continue;
            } else {
              let _Object5 = Object;
              let definePropertyResult2 = Object.defineProperty(obj1, key10037, ownPropertyDescriptor);
              continue;
            }
            continue;
          }
          continue;
        }
        continue;
      }
      obj1.default = _module1;
      value = obj1;
      if (obj2) {
        const result = obj2.set(_module1, obj1);
        value = obj1;
      }
    }
    const obj4 = { default: null };
    obj4.default = _module1;
    value = obj4;
  } else {
    value = _module1;
  }
  closure_4 = value;
  const Component = closure_3().Component;
  class Try extends Component {
    constructor() {
      merged = Object.assign(this, new.target);
      closure_129_0 = merged;
      merged.state = { error: "type" };
      merged.retry = function retry() { /* body not rendered: F9375 */ };
      return merged;
    }
    static getDerivedStateFromError(global) {
      hideAsyncResult = closure_1_4.hideAsync();
      obj = { error: global };
      return obj;
    }
    render() {
      error = this.state.error;
      if (error) {
        tmp4 = closure_1_2;
        obj = { error: null, retry: null };
        obj.error = error;
        obj.retry = tmp.retry;
        return closure_1_2().jsx(tmp2, obj);
      } else {
        return tmp3;
      }
    }
  }
  const prototype = Try.prototype;
  closure_7 = Try;
  closure_6 = Try;
}
