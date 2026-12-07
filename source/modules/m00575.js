module.exports = function f577(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  exports.selectAssetSource = function selectAssetSource() {
  var arg0;

  let uri;
  const PixelRatio = closure_1.PixelRatio;
  const _default = closure_2.default;
  const pickScaleResult = _default.pickScale(arg0.scales, PixelRatio.get());
  closure_129_0 = pickScaleResult;
  const scales = arg0.scales;
  const findIndexResult = scales.findIndex(function() {
  var arg0;

  return arg0 === closure_0;

});
  const fileHashes = arg0.fileHashes;
  let hash;
  const tmp = closure_1;
  if (fileHashes != null) {
    hash = fileHashes[findIndexResult];
  }
  if (hash > null) {
    const fileHashes2 = arg0.fileHashes;
    let first;
    if (fileHashes2 != null) {
      first = fileHashes2[0];
    }
    hash = first;
  }
  if (hash > null) {
    hash = arg0.hash;
  }
  if (arg0.fileUris) {
    let first1 = arg0.fileUris[findIndexResult];
    if (first1 > null) {
      first1 = arg0.fileUris[0];
    }
    uri = first1;
  } else {
    uri = arg0.uri;
  }
  if (uri) {
    let href = uri;
    if (closure_3.manifestBaseUrl) {
      const _URL2 = URL;
      const self5 = this;
      const self6 = this;
      const uRL = new URL(uri, tmp27.manifestBaseUrl);
      href = uRL.href;
    }
    const obj1 = { uri: null, hash: null };
    obj1.uri = href;
    obj1.hash = hash;
    return obj1;
  } else {
    let str = "";
    let str2 = "";
    if (pickScaleResult < 1) {
      const _HermesInternal = HermesInternal;
      str2 = "@" + pickScaleResult + "x";
    }
    if (arg0.type) {
      const _encodeURIComponent = encodeURIComponent;
      const _HermesInternal2 = HermesInternal;
      str = "." + encodeURIComponent(arg0.type);
    }
    const _encodeURIComponent2 = encodeURIComponent;
    const _HermesInternal3 = HermesInternal;
    const combined = "/" + encodeURIComponent(arg0.name) + str2 + str;
    const _URLSearchParams = URLSearchParams;
    const obj = { platform: "android", hash: null };
    obj.hash = arg0.hash;
    const self = this;
    const self2 = this;
    const uRLSearchParams = new URLSearchParams(obj);
    const obj2 = /^https?:\/\//;
    if (obj2.test(arg0.httpServerLocation)) {
      const obj8 = { uri: null, hash: null };
      obj8.uri = `${arg0.httpServerLocation}${tmp10}?${tmp12}`;
      obj8.hash = hash;
      return obj8;
    } else {
      const manifest2 = closure_3.getManifest2();
      let developer;
      const tmp13 = closure_3;
      if (manifest2 != null) {
        const extra = manifest2.extra;
        if (extra != null) {
          const expoGo = extra.expoGo;
          if (expoGo != null) {
            developer = expoGo.developer;
          }
        }
      }
      let tmp16 = null;
      if (developer) {
        let bundleOrigin = closure_0.getBundleOrigin();
        if (!bundleOrigin) {
          const extra2 = manifest2.extra;
          let debuggerHost;
          if (extra2 != null) {
            const expoGo2 = extra2.expoGo;
            if (expoGo2 != null) {
              debuggerHost = expoGo2.debuggerHost;
            }
          }
          bundleOrigin = null;
          if (debuggerHost) {
            const manifestBaseUrl = tmp13.manifestBaseUrl;
            let startsWithResult;
            if (manifestBaseUrl != null) {
              startsWithResult = manifestBaseUrl.startsWith("https://");
            }
            let str8 = "http://";
            if (startsWithResult) {
              str8 = "https://";
            }
            bundleOrigin = str8 + debuggerHost;
          }
        }
        tmp16 = bundleOrigin;
      }
      if (tmp16) {
        const _URL = URL;
        const self3 = this;
        const self4 = this;
        const uRL1 = new URL(arg0.httpServerLocation + combined, tmp16);
        const searchParams = uRL1.searchParams;
        const result = searchParams.set("platform", "android");
        const searchParams2 = uRL1.searchParams;
        const result1 = searchParams2.set("hash", arg0.hash);
        const obj9 = { uri: null, hash: null };
        obj9.uri = uRL1.href;
        obj9.hash = hash;
        return obj9;
      } else if (tmp.NativeModules.ExponentKernel) {
        const obj10 = { uri: null, hash: null };
        const _encodeURIComponent3 = encodeURIComponent;
        const _HermesInternal4 = HermesInternal;
        obj10.uri = "https://classic-assets.eascdn.net/~assets/" + encodeURIComponent(hash);
        obj10.hash = hash;
        return obj10;
      } else {
        const obj11 = { uri: "", hash: null };
        obj11.hash = hash;
        return obj11;
      }
    }
  }

};
  exports.resolveUri = function resolveUri() {
  var arg0;

  let href = arg0;
  if (closure_3.manifestBaseUrl) {
    const _URL = URL;
    const self = this;
    const self2 = this;
    const uRL = new URL(arg0, tmp.manifestBaseUrl);
    href = uRL.href;
  }
  return href;

};
  const _module = require(291);
  closure_0 = require(566);
  closure_1 = require(300);
  const _module1 = require(576);
  if (!_module1) {
    const obj = { default: null };
    obj.default = _module1;
    tmp4 = obj;
  } else {
    tmp4 = _module1;
  }
  closure_2 = tmp4;
  closure_3 = require(577);
}
