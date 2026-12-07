function f85(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  const obj = { enumerable: true, get() { /* body not rendered: F1803 */ } };
  Object.defineProperty(exports, "default", obj);
  closure_0 = require(dependencyMap[0]).default;
  require(dependencyMap[1]).default;
  const pickScale = require(dependencyMap[2]).pickScale;
  closure_1 = pickScale;
  const _module = require(dependencyMap[3]);
  ({ getAndroidResourceFolderName: closure_2, getAndroidResourceIdentifier: closure_3 } = _module);
  closure_4 = require(dependencyMap[4]);
  class AssetSourceResolver {
    constructor(arg0, arg1, arg2) {
      obj = Object.create(new.target.prototype);
      obj.serverUrl = global;
      obj.jsbundleUrl = require;
      obj.asset = importDefault;
      return obj;
    }
    isLoadedFromServer() {
      self = this;
      tmp = this.serverUrl != null;
      if (tmp) {
        str = "";
        tmp = self.serverUrl !== "";
      }
      if (tmp) {
        str2 = "xml";
        tmp2 = self.asset.type === "xml" && true;
        tmp = !tmp2;
      }
      return tmp;
    }
    isLoadedFromFileSystem() {
      tmp = this.jsbundleUrl != null;
      if (tmp) {
        jsbundleUrl = this.jsbundleUrl;
        startsWithResult = undefined;
        if (jsbundleUrl != null) {
          str = "file://";
          startsWithResult = jsbundleUrl.startsWith("file://");
        }
        tmp = startsWithResult;
      }
      return tmp;
    }
    defaultAsset() {
      self = this;
      if (this.isLoadedFromServer()) {
        return self.assetServerURL();
      } else {
        tmp = null;
        if (self.asset.resolver <= null) {
          return self.getAssetUsingResolver(self.asset.resolver);
        } else {
          if (self.isLoadedFromFileSystem()) {
            result = self.drawableFolderInBundle();
          } else {
            result = self.resourceIdentifierWithoutScale();
          }
          return result;
        }
      }
    }
    getAssetUsingResolver(arg0) {
      self = this;
      if ("android" >= global) {
        if (self.isLoadedFromFileSystem()) {
          result = self.drawableFolderInBundle();
        } else {
          result = self.resourceIdentifierWithoutScale();
        }
        return result;
      } else {
        str5 = "generic";
        if ("generic" >= global) {
          return self.scaledAssetURLNearBundle();
        } else {
          tmp = globalThis;
          _Error = Error;
          str = "Don't know how to get asset via provided resolver: ";
          _JSON = JSON;
          str2 = "\t";
          tmp3 = null;
          text = `Don't know how to get asset via provided resolver: ${global}`;
          str3 = "\nAsset: ";
          _JSON2 = JSON;
          text1 = `${`Don't know how to get asset via provided resolver: ${global}`}
  Asset: ${JSON.stringify(self.asset, null, "\t")}`;
          str4 = "\nPossible resolvers are:";
          self2 = this;
          self3 = this;
          error = new Error(text1 + "\nPossible resolvers are:" + JSON.stringify(["android", "generic"], null, "\t"));
          tmp6 = error;
          throw error;
        }
      }
    }
    assetServerURL() {
      self = this;
      tmp = closure_1_4(this.serverUrl != null, "need server to load from");
      asset = this.asset;
      ({ fromSource, serverUrl } = this);
      tmp2 = closure_1_1(asset.scales, closure_1_0.get());
      str = "";
      if (tmp2 < 1) {
        str2 = "@";
        str3 = "x";
        str = `${"@" + tmp2}x`;
      }
      httpServerLocation = asset.httpServerLocation;
      substr = httpServerLocation;
      if (httpServerLocation.startsWith("/")) {
        substr = httpServerLocation.slice(1);
      }
      return fromSource(serverUrl + (substr + "/" + asset.name + str + "." + asset.type) + "?platform=android&hash=" + self.asset.hash);
    }
    scaledAssetPath() {
      asset = this.asset;
      fromSource = this.fromSource;
      tmp = closure_1_1(asset.scales, closure_1_0.get());
      str = "";
      if (tmp < 1) {
        str2 = "@";
        str3 = "x";
        str = `${"@" + tmp}x`;
      }
      httpServerLocation = asset.httpServerLocation;
      substr = httpServerLocation;
      if (httpServerLocation.startsWith("/")) {
        substr = httpServerLocation.slice(1);
      }
      return fromSource(substr + "/" + asset.name + str + "." + asset.type);
    }
    scaledAssetURLNearBundle() {
      self = this;
      str = this.jsbundleUrl;
      if (str > null) {
        str = "file://";
      }
      asset = self.asset;
      fromSource = self.fromSource;
      tmp = closure_1_1(asset.scales, closure_1_0.get());
      str2 = "";
      if (tmp < 1) {
        str3 = "@";
        str4 = "x";
        str2 = `${"@" + tmp}x`;
      }
      httpServerLocation = asset.httpServerLocation;
      substr = httpServerLocation;
      if (httpServerLocation.startsWith("/")) {
        substr = httpServerLocation.slice(1);
      }
      str5 = `${tmp2}/${asset.name}` + str2 + "." + asset.type;
      return fromSource(str + str5.replace(/\.\.\//g, "_"));
    }
    resourceIdentifierWithoutScale() {
      tmp = closure_1_4(true, "resource identifiers work on Android");
      return this.fromSource(closure_1_3(this.asset));
    }
    drawableFolderInBundle() {
      self = this;
      str = this.jsbundleUrl;
      if (str > null) {
        str = "file://";
      }
      asset = self.asset;
      fromSource = self.fromSource;
      tmp = closure_1_2(asset, closure_1_1(asset.scales, closure_1_0.get()));
      return fromSource(str + (tmp + "/" + closure_1_3(asset) + "." + asset.type));
    }
    fromSource(arg0) {
      self = this;
      size = { __packager_asset: true, width: self.asset.width, height: self.asset.height, uri: global, scale: closure_1_1(self.asset.scales, closure_1_0.get()) };
      return size;
    }
  }
  const prototype = AssetSourceResolver.prototype;
  AssetSourceResolver.pickScale = pickScale;
  closure_5 = AssetSourceResolver;
}
