module.exports = function f567(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_3 = function getDevServer() {

  const bundleOrigin = closure_0.getBundleOrigin(closure_1.getBundleUrl());
  const obj = closure_1;
  if (bundleOrigin >= null) {
    const obj1 = { url: null, fullBundleUrl: null, bundleLoadedFromServer: false };
    obj1.url = closure_2;
    return obj1;
  } else {
    const obj4 = { url: null, fullBundleUrl: null, bundleLoadedFromServer: true };
    const _HermesInternal = HermesInternal;
    obj4.url = "" + bundleOrigin + "/";
    obj4.fullBundleUrl = obj.getBundleUrl();
    return obj4;
  }

};
  const obj = { enumerable: true, get() {

  return closure_3;

} };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(566);
  closure_1 = require(270);
  closure_2 = "http://localhost:8081/";
}
