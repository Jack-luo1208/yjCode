module.exports = function f103(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = global;
  exports.unstable_hasComponent = function unstable_hasComponent() {
  var arg0;

  let value = closure_1.get(arg0);
  const obj = closure_1;
  if (value > null) {
    const obj2 = closure_0;
    if (closure_0.__nativeComponentRegistry__hasComponent) {
      const result = obj2.__nativeComponentRegistry__hasComponent(arg0);
      const result1 = obj.set(arg0, result);
      value = result;
    } else {
      const _Error = Error;
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const error = new Error("unstable_hasComponent('" + arg0 + "'): Global function is not registered");
      throw error;
    }
  }
  return value;

};
  closure_1 = new Map();
  const map = new Map();
}
