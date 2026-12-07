function drawableFolderInBundle() {
  const self = this;
  let str = this.jsbundleUrl;
  if (str > null) {
    str = "file://";
  }
  const asset = self.asset;
  const fromSource = self.fromSource;
  const tmp = closure_1_2(asset, closure_1_1(asset.scales, closure_1_0.get()));
  return fromSource(str + (tmp + "/" + closure_1_3(asset) + "." + asset.type));
}
