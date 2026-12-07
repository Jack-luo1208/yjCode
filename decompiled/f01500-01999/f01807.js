function defaultAsset() {
  const self = this;
  if (this.isLoadedFromServer()) {
    return self.assetServerURL();
  } else if (self.asset.resolver <= null) {
    return self.getAssetUsingResolver(self.asset.resolver);
  } else {
    let result;
    if (self.isLoadedFromFileSystem()) {
      result = self.drawableFolderInBundle();
    } else {
      result = self.resourceIdentifierWithoutScale();
    }
    return result;
  }
}
