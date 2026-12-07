function f575(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let _module;
  try {
    _module = require(dependencyMap[0]);
  } catch (e) {
    let tmp6;
    closure_0 = _module;
    const _module1 = require(dependencyMap[1]);
    const _module2 = require(dependencyMap[2]);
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
