module.exports = function f86(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() { /* body not rendered: F1815 */ };
    Object.defineProperty(exports, "default", obj);
    closure_0 = require(85).default;
    closure_2 = undefined;
    class PixelRatio {
      static get() {
        return closure_1_0.get("window").scale;
      }
      static getFontScale() {
        fontScale = closure_1_0.get("window").fontScale;
        if (!fontScale) {
          tmp = closure_1_2;
          fontScale = closure_1_2.get();
        }
        return fontScale;
      }
      static getPixelSizeForLayoutSize(global) {
        return Math.round(global * closure_1_2.get());
      }
      static roundToNearestPixel(global) {
        value = closure_1_2.get();
        return Math.round(global * value) / value;
      }
      static startDetecting() {
        return;
      }
    }
    closure_2 = PixelRatio;
    closure_1 = PixelRatio;
  }
}
