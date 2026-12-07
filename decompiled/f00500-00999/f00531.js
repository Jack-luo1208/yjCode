function f531(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  const obj = { enumerable: true, get() { /* body not rendered: F4546 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  class Position {
    constructor(arg0, arg1) {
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
