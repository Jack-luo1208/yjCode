module.exports = function f486(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    let tmp8;
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "default", obj);
    const _module = require(485);
    if (!_module) {
      const obj1 = { default: null };
      obj1.default = _module;
      tmp8 = obj1;
    } else {
      tmp8 = _module;
    }
    closure_0 = tmp8;
    const obj4 = { getString: null, setString: null };
    obj4.getString = function getString() {

  const _default = closure_0.default;
  return _default.getString();

};
    obj4.setString = function setString() {
  var arg0;

  let setString;
  try {
    setString = closure_0.default.setString;
  } catch (e) {
    setString(arg0);
  }

};
    closure_1 = obj4;
  }
}
