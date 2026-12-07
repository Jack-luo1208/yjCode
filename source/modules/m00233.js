module.exports = function f235(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function getCachedComponentWithDisplayName() {
  var arg0;

  let value = closure_0.get(arg0);
  const obj = closure_0;
  if (!value) {
    class ComponentWithDisplayName {
      constructor(arg0) {
        return arg0.children;
      }
    }
    ComponentWithDisplayName.displayName = arg0;
    const result = obj.set(arg0, ComponentWithDisplayName);
    value = ComponentWithDisplayName;
  }
  return value;

};
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(50);
  closure_0 = new Map();
  const map = new Map();
}
