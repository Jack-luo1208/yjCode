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
      const result = setCustomSourceTransformer(function expoAssetTransformer() {
  var arg0;

  if ("fileHashes" in arg0.asset) {
    if (arg0.asset.fileHashes) {
      const Asset = closure_0.Asset;
      const fromMetadataResult = Asset.fromMetadata(arg0.asset);
      const uri = fromMetadataResult.uri;
      const tmp3 = fromMetadataResult;
      if (uri.startsWith(closure_0.ANDROID_EMBEDDED_URL_BASE_RESOURCE)) {
        return arg0.resourceIdentifierWithoutScale();
      } else {
        return arg0.fromSource(tmp3.downloaded ? fromMetadataResult.localUri : fromMetadataResult.uri);
      }
    }
  }
  return arg0.defaultAsset();

});
    }
  }
}
