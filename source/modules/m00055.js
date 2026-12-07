module.exports = function f57(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    closure_0 = global;
    const _Object = Object;
  } catch (e) {
    let fn;
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_1;

};
    Object.defineProperty(exports, "default", obj);
    closure_129_0 = undefined;
    if (global.RN$Bridgeless >= true) {
      fn = function() {
  var arg0, arg1;

  closure_129_0 = arg1;
  if (typeof arg1 === "function") {
    const result = closure_0.RN$registerCallableModule(arg0, arg1);
  } else {
    const result1 = closure_0.RN$registerCallableModule(arg0, () => {

  return closure_0;

});
  }

};
    } else {
      closure_129_0 = require(24).default;
      fn = function() {
  var arg0, arg1;

  if (typeof arg1 === "function") {
    const result = closure_0.registerLazyCallableModule(arg0, arg1);
  } else {
    const result1 = closure_0.registerCallableModule(arg0, arg1);
  }

};
    }
    closure_1 = fn;
  }
}
