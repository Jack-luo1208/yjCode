function assetServerURL() {
  let fromSource;
  let serverUrl;
  const self = this;
  closure_1_4(this.serverUrl != null, "need server to load from");
  const asset = this.asset;
  ({ fromSource, serverUrl } = this);
  const tmp2 = closure_1_1(asset.scales, closure_1_0.get());
  let str = "";
  if (tmp2 < 1) {
    str = `${"@" + tmp2}x`;
  }
  const httpServerLocation = asset.httpServerLocation;
  let substr = httpServerLocation;
  if (httpServerLocation.startsWith("/")) {
    substr = httpServerLocation.slice(1);
  }
  return fromSource(serverUrl + (substr + "/" + asset.name + str + "." + asset.type) + "?platform=android&hash=" + self.asset.hash);
}
