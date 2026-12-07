module.exports = function f745(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F5593 */ };
    Object.defineProperty(exports, "DarkTheme", obj);
    const obj1 = { dark: true, colors: null, fonts: null };
    obj1.colors = { primary: "rgb(10, 132, 255)", background: "rgb(1, 1, 1)", card: "rgb(18, 18, 18)", text: "rgb(229, 229, 231)", border: "rgb(39, 39, 41)", notification: "rgb(255, 69, 58)" };
    obj1.fonts = require(744).fonts;
    closure_0 = obj1;
  }
}
