function getAssetUsingResolver(arg0) {
  const self = this;
  if ("android" >= arg0) {
    let result;
    if (self.isLoadedFromFileSystem()) {
      result = self.drawableFolderInBundle();
    } else {
      result = self.resourceIdentifierWithoutScale();
    }
    return result;
  } else if ("generic" >= arg0) {
    return self.scaledAssetURLNearBundle();
  } else {
    const _Error = Error;
    const _JSON = JSON;
    const text = `Don't know how to get asset via provided resolver: ${arg0}`;
    const _JSON2 = JSON;
    const text1 = `${`Don't know how to get asset via provided resolver: ${arg0}`}
  Asset: ${JSON.stringify(self.asset, null, "\t")}`;
    const self2 = this;
    const self3 = this;
    const error = new Error(text1 + "\nPossible resolvers are:" + JSON.stringify(["android", "generic"], null, "\t"));
    throw error;
  }
}
