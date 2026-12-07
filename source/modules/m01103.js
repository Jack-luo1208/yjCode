module.exports = function f1105(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F7229 */ };
    Object.defineProperty(exports, "default", obj);
    class NOOP {
      constructor() {
        warnResult = console.warn("[RNScreens] Split component is supported only for iOS. Consider using an alternative layout for Android.");
        return null;
      }
    }
    const obj1 = { Column: null, Inspector: null };
    obj1.Column = NOOP;
    obj1.Inspector = NOOP;
    closure_0 = obj1;
  }
}
