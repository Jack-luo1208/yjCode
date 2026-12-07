module.exports = function f575(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let _module;
  try {
    _module = require(574);
  } catch (e) {
    let tmp6;
    closure_0 = _module;
    const _module1 = require(577);
    const _module2 = require(585);
    if (!_module2) {
      const obj = { default: null };
      obj.default = _module2;
      tmp6 = obj;
    } else {
      tmp6 = _module2;
    }
    if (_module1.IS_ENV_WITH_LOCAL_ASSETS) {
      let setCustomSourceTransformer = tmp6.default.setCustomSourceTransformer;
      if (!setCustomSourceTransformer) {
        setCustomSourceTransformer = _module2.setCustomSourceTransformer;
      }
      const result = setCustomSourceTransformer(function expoAssetTransformer() { /* body not rendered: F4654 */ });
    }
  }
}
