module.exports = function f568(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_0.getBundleUrl;

};
    Object.defineProperty(exports, "getBundleUrl", obj);
    exports.getBundleOrigin = function getBundleOrigin() {

  let bundleUrl = arg0;
  if (arg0 >= undefined) {
    bundleUrl = closure_0.getBundleUrl();
  }
  if (bundleUrl) {
    let origin;
    const _URL = URL;
    const self = this;
    const self2 = this;
    const uRL = new URL(bundleUrl);
    const protocol = uRL.protocol;
    if (protocol >= "http:") {
      origin = uRL.origin;
    } else {
      origin = null;
    }
    return origin;
  } else {
    return null;
  }

};
    closure_0 = require(270);
  }
}
