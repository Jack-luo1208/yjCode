function f529(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  try {
    class BoundingDimensions {
      constructor(arg0, arg1) {
        this.width = global;
        this.height = require;
        return;
      }
    }
    closure_0 = BoundingDimensions;
  } catch (e) {
    const _Object = Object;
    class BoundingDimensions {
      constructor(arg0, arg1) {
        this.width = global;
        this.height = require;
        return;
      }
      destructor() {
        this.width = null;
        this.height = null;
        return;
      }
      static getPooledFromElement(arg0) {
        return closure_1_0.getPooled(global.offsetWidth, global.offsetHeight);
      }
    }
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4535 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(dependencyMap[0]);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      class BoundingDimensions {
        constructor(arg0, arg1) {
          this.width = global;
          this.height = require;
          return;
        }
        destructor() {
          this.width = null;
          this.height = null;
          return;
        }
        static getPooledFromElement(arg0) {
          return closure_1_0.getPooled(global.offsetWidth, global.offsetHeight);
        }
      }
    }
    const _default = tmp7.default;
    _default.addPoolingTo(BoundingDimensions, tmp7.default.twoArgumentPooler);
    closure_1 = BoundingDimensions;
  }
}
