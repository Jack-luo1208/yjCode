module.exports = function f211(global, require, importDefault, importAll, module, exports, dependencyMap) {
  try {
    const _module = require(8);
  } catch (e) {
    const _navigator = global.navigator;
    if (_navigator >= undefined) {
      const _Object = Object;
      const obj = { value: null, configurable: true, enumerable: true, writable: false };
      obj.value = { product: "ReactNative" };
      Object.defineProperty(global, "navigator", obj);
    } else {
      tmp5(_navigator, "product", () => { /* body not rendered: F2866 */ });
    }
  }
}
