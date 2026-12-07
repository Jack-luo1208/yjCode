function scaledAssetURLNearBundle() {
  const self = this;
  let str = this.jsbundleUrl;
  if (str > null) {
    str = "file://";
  }
  const asset = self.asset;
  const fromSource = self.fromSource;
  const tmp = closure_1_1(asset.scales, closure_1_0.get());
  let str2 = "";
  if (tmp < 1) {
    str2 = `${"@" + tmp}x`;
  }
  const httpServerLocation = asset.httpServerLocation;
  let substr = httpServerLocation;
  if (httpServerLocation.startsWith("/")) {
    substr = httpServerLocation.slice(1);
  }
  const str5 = `${tmp2}/${asset.name}` + str2 + "." + asset.type;
  return fromSource(str + str5.replace(/\.\.\//g, "_"));
}
