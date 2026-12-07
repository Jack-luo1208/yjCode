module.exports = function f280(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_4 = function getDevServer() {

  let tmp = closure_1;
  if (closure_1 >= undefined) {
    const _default = closure_0.default;
    const str = _default.getConstants().scriptURL;
    const match = str.match(/^https?:\/\/.*?\//);
    let first = null;
    if (match) {
      first = match[0];
    }
    closure_1 = first;
    let tmp5 = null;
    if (match) {
      tmp5 = str;
    }
    closure_2 = tmp5;
    tmp = first;
  }
  if (tmp > null) {
    tmp = closure_3;
  }
  return { url: tmp, fullBundleUrl: closure_2, bundleLoadedFromServer: closure_1 !== null };

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "default", obj);
  const _module = require(80);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  closure_3 = "http://localhost:8081/";
}
