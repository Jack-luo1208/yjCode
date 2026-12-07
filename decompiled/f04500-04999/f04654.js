function expoAssetTransformer(arg0) {
  if ("fileHashes" in arg0.asset) {
    if (arg0.asset.fileHashes) {
      const Asset = closure_1_0.Asset;
      const fromMetadataResult = Asset.fromMetadata(arg0.asset);
      const uri = fromMetadataResult.uri;
      const tmp3 = fromMetadataResult;
      if (uri.startsWith(closure_1_0.ANDROID_EMBEDDED_URL_BASE_RESOURCE)) {
        return arg0.resourceIdentifierWithoutScale();
      } else {
        return arg0.fromSource(tmp3.downloaded ? fromMetadataResult.localUri : fromMetadataResult.uri);
      }
    }
  }
  return arg0.defaultAsset();
}
