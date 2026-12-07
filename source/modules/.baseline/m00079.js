module.exports = function f81(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_7 = function getDevServerURL() { /* body not rendered: F1790 */ };
  closure_8 = function getScriptURL() { /* body not rendered: F1791 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F1795 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(80);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  function resolveAssetSource() { /* body not rendered: F1794 */ }
  closure_0 = tmp4;
  function setCustomSourceTransformer() { /* body not rendered: F1792 */ }
  function addCustomSourceTransformer() { /* body not rendered: F1793 */ }
  closure_1 = require(82).AssetRegistry;
  closure_2 = require(83).default;
  closure_3 = [];
  resolveAssetSource.pickScale = require(90).pickScale;
  resolveAssetSource.setCustomSourceTransformer = setCustomSourceTransformer;
  resolveAssetSource.addCustomSourceTransformer = addCustomSourceTransformer;
  closure_9 = resolveAssetSource;
}
