function f811(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const AssetRegistry = require(dependencyMap[0]).AssetRegistry;
  const obj = { registerAsset: AssetRegistry.registerAsset, getAssetByID: AssetRegistry.getAssetByID };
  module.exports = obj;
}
