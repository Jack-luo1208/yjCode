function scaledAssetPath() {
  const asset = this.asset;
  const fromSource = this.fromSource;
  const tmp = closure_1_1(asset.scales, closure_1_0.get());
  let str = "";
  if (tmp < 1) {
    str = `${"@" + tmp}x`;
  }
  const httpServerLocation = asset.httpServerLocation;
  let substr = httpServerLocation;
  if (httpServerLocation.startsWith("/")) {
    substr = httpServerLocation.slice(1);
  }
  return fromSource(substr + "/" + asset.name + str + "." + asset.type);
}
