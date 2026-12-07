module.exports = function f529(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    class BoundingDimensions {
      constructor(global, require) {
        this.width = global;
        this.height = require;
        return;
      }
    }
    closure_0 = BoundingDimensions;
  } catch (e) {
    const _Object = Object;
    class BoundingDimensions {
      constructor(global, require) {
        this.width = global;
        this.height = require;
        return;
      }
      destructor() {
        this.width = null;
        this.height = null;
        return;
      }
      static getPooledFromElement(global) {
        return closure_1_0.getPooled(global.offsetWidth, global.offsetHeight);
      }
    }
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F4535 */ };
    Object.defineProperty(exports, "default", obj);
    const _module = require(528);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      class BoundingDimensions {
        constructor(global, require) {
          this.width = global;
          this.height = require;
          return;
        }
        destructor() {
          this.width = null;
          this.height = null;
          return;
        }
        static getPooledFromElement(global) {
          return closure_1_0.getPooled(global.offsetWidth, global.offsetHeight);
        }
      }
    }
    const _default = tmp7.default;
    _default.addPoolingTo(BoundingDimensions, tmp7.default.twoArgumentPooler);
    closure_1 = BoundingDimensions;
  }
}
