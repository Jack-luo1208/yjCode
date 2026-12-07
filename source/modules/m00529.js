module.exports = function f531(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4546 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(528);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  class Position {
    constructor(global, require) {
      this.left = global;
      this.top = require;
      return;
    }
    destructor() {
      this.left = null;
      this.top = null;
      return;
    }
  }
  const _default = tmp4.default;
  _default.addPoolingTo(Position, tmp4.default.twoArgumentPooler);
  closure_0 = Position;
}
