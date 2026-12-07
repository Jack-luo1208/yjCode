module.exports = function f48(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let obj2;
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(21);
  closure_129_0 = _module;
  closure_129_1 = undefined;
  if (!_module) {
    const obj1 = {};
    closure_129_1 = obj1;
    if (_module) {
      const _Object = Object;
      const keys = Object.keys(_module);
      const item = keys.forEach(function() {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10191 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj1.default = _module;
    obj2 = obj1;
  } else {
    obj2 = _module;
  }
  require(47).default;
  closure_0 = obj2.getEnforcing("ExceptionsManager");
  const obj5 = { reportFatalException() {
  var arg0, arg1, arg2;

  closure_0.reportFatalException(arg0, arg1, arg2);

}, reportSoftException() {
  var arg0, arg1, arg2;

  closure_0.reportSoftException(arg0, arg1, arg2);

}, dismissRedbox() {

  const obj = closure_0;
  if (closure_0.dismissRedbox) {
    obj.dismissRedbox();
  }

}, reportException() {
  var arg0;

  const obj = closure_0;
  if (closure_0.reportException) {
    obj.reportException(arg0);
  } else {
    const obj2 = closure_1;
    if (arg0.isFatal) {
      obj2.reportFatalException(arg0.message, arg0.stack, arg0.id);
    } else {
      obj2.reportSoftException(arg0.message, arg0.stack, arg0.id);
    }
  }

} };
  closure_1 = obj5;
  closure_2 = obj5;
}
