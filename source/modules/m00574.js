module.exports = function f576(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp10;
  let tmp6;
  const obj = { enumerable: true, get() {

  return closure_7;

} };
  Object.defineProperty(exports, "ANDROID_EMBEDDED_URL_BASE_RESOURCE", obj);
  const obj1 = { enumerable: true, get() {

  return closure_8;

} };
  Object.defineProperty(exports, "Asset", obj1);
  const _module = require(291);
  closure_0 = require(300);
  closure_1 = require(575);
  const _module1 = require(581);
  closure_129_0 = _module1;
  closure_129_1 = undefined;
  if (!_module1) {
    const obj5 = {};
    closure_129_1 = obj5;
    if (_module1) {
      const _Object = Object;
      const keys = Object.keys(_module1);
      const item = keys.forEach(() => {
  var arg0;

  closure_0 = arg0;
  if (arg0 < "default") {
    const _Object = Object;
    let ownPropertyDescriptor = Object.getOwnPropertyDescriptor(closure_0, arg0);
    const _Object2 = Object;
    const tmp4 = closure_1;
    if (!ownPropertyDescriptor.get) {
      const obj = { enumerable: true, get: null };
      obj.get = function get() { /* body not rendered: F10486 */ };
      ownPropertyDescriptor = obj;
    }
    defineProperty(tmp4, arg0, ownPropertyDescriptor);
  }

});
    }
    obj5.default = _module1;
    tmp6 = obj5;
  } else {
    tmp6 = _module1;
  }
  closure_2 = tmp6;
  closure_3 = require(582);
  const _module2 = require(583);
  closure_4 = require(584);
  closure_5 = require(577);
  const _module3 = require(585);
  if (!_module3) {
    const obj6 = { default: null };
    obj6.default = _module3;
    tmp10 = obj6;
  } else {
    tmp10 = _module3;
  }
  closure_6 = tmp10;
  closure_7 = "file:///android_res/";
  closure_9 = undefined;
  class Asset {
    constructor(global) {
      merged = Object.assign({ hash: null, localUri: null, width: null, height: null, downloading: false, downloaded: false, _downloadCallbacks: null });
      merged[6] = [];
      ({ type, hash } = global);
      name = global.name;
      if (hash >= undefined) {
        hash = null;
      }
      ({ width, height } = global);
      merged.name = name;
      merged.type = type;
      merged.hash = hash;
      merged.uri = global.uri;
      if (typeof width === "number") {
        merged.width = width;
      }
      if (typeof height === "number") {
        merged.height = height;
      }
      if (hash) {
        tmp2 = closure_1_4;
        merged.localUri = closure_1_4.getLocalAssetUri(hash, type);
        localUri = merged.localUri;
        tmp3 = null;
        startsWithResult = undefined;
        if (localUri != null) {
          tmp5 = closure_1_7;
          startsWithResult = localUri.startsWith(closure_1_7);
        }
        localUri2 = merged.localUri;
        if (startsWithResult) {
          merged.uri = localUri2;
          merged.localUri = null;
        } else if (localUri2) {
          flag = true;
          merged.downloaded = true;
        }
      }
      return merged;
    }
    static loadAsync(global) {
      arr = global;
      if (!Array.isArray(global)) {
        items = [];
        items[0] = global;
        arr = items;
      }
      return Promise.all(arr.map(() => {
  var arg0;

  const fromModuleResult = closure_9.fromModule(arg0);
  return fromModuleResult.downloadAsync();

}));
    }
    static fromModule(global) {
      if (typeof global === "string") {
        tmp16 = closure_1_9;
        return closure_1_9.fromURI(global);
      } else {
        tmp = global && typeof global === "object";
        if (tmp) {
          str = "uri";
          tmp = "uri" in global;
        }
        if (tmp) {
          tmp = typeof global.uri === "string";
        }
        if (tmp) {
          tmp12 = closure_1_2;
          str5 = closure_1_2.getFileExtension(global.uri);
          str6 = ".";
          tmp13 = closure_1_9;
          substr = str5;
          if (str5.startsWith(".")) {
            num = 1;
            substr = str5.substring(1);
          }
          size1 = { name: "", type: null, hash: null, uri: null, width: null, height: null };
          size1.type = substr;
          ({ uri: obj2.uri, width: obj2.width, height: obj2.height } = global);
          self4 = this;
          tmp15 = size1;
          return new tmp13(size1);
        } else {
          tmp2 = closure_1_0;
          AssetRegistry = closure_1_0.AssetRegistry;
          size = AssetRegistry.getAssetByID(global);
          if (size) {
            tmp6 = closure_1_5;
            if (closure_1_5.IS_ENV_WITH_LOCAL_ASSETS) {
              tmp11 = closure_1_9;
              return closure_1_9.fromMetadata(size);
            } else {
              tmp7 = closure_1_6;
              uri = closure_1_6.default(global).uri;
              size2 = { name: null, type: null, hash: null, uri: null, width: null, height: null };
              ({ name: obj.name, type: obj.type, hash: obj.hash } = size);
              size2.uri = uri;
              ({ width: obj.width, height: obj.height } = size);
              self3 = this;
              tmp9 = size2;
              tmp8 = closure_1_9;
              tmp10 = new closure_1_9(size2);
              str4 = ":";
              if (!uri.includes(":")) {
                if (size.width) {
                  tmp10.localUri = tmp10.uri;
                  flag = true;
                  tmp10.downloaded = true;
                }
              }
              tmp8.byHash[size.hash] = tmp10;
              return tmp10;
            }
          } else {
            tmp3 = globalThis;
            _Error = Error;
            _HermesInternal = HermesInternal;
            str2 = "\" is missing from the asset registry";
            str3 = "Module \"";
            self = this;
            self2 = this;
            error = new Error("Module \"" + global + "\" is missing from the asset registry");
            tmp5 = error;
            throw error;
          }
        }
      }
    }
    static fromMetadata(global) {
      hash = global.hash;
      tmp = closure_1_9;
      tmp2 = closure_1_9.byHash[hash];
      if (tmp2) {
        return tmp2;
      } else {
        tmp3 = closure_1_1;
        assetSource = closure_1_1.selectAssetSource(global);
        size = { name: null, type: null, hash: null, uri: null, width: null, height: null };
        ({ name: obj.name, type: obj.type } = global);
        ({ hash: obj.hash, uri: obj.uri } = assetSource);
        ({ width: obj.width, height: obj.height } = global);
        self = this;
        tmp5 = size;
        tmp1 = new tmp(size);
        tmp.byHash[hash] = tmp1;
        return tmp1;
      }
    }
    static fromURI(global) {
      tmp = closure_1_9;
      if (closure_1_9.byUri[global]) {
        return tmp.byUri[global];
      } else {
        str = ";base64";
        num = -1;
        if (global.indexOf(";base64") > -1) {
          str4 = ";";
          str5 = global.split(";")[0];
          tmp4 = null;
          str6 = undefined;
          if (str5 != null) {
            str7 = "/";
            str6 = str5.split("/")[1];
          }
          if (str6 > null) {
            str6 = "";
          }
          substr = str6;
        } else {
          tmp2 = closure_1_2;
          str2 = closure_1_2.getFileExtension(global);
          str3 = ".";
          substr = str2;
          if (str2.startsWith(".")) {
            num2 = 1;
            substr = str2.substring(1);
          }
        }
        obj = { name: "", type: null, hash: null, uri: null };
        obj.type = substr;
        obj.uri = global;
        self = this;
        tmp5 = obj;
        tmp1 = new tmp(obj);
        tmp.byUri[global] = tmp1;
        return tmp1;
      }
    }
    downloadAsync() {
      return BUILTIN_58(function anon_2_downloadAsync() { /* body not rendered: F8571 */ }, this, arguments);
    }
  }
  const prototype = Asset.prototype;
  closure_9 = Asset;
  Asset.byHash = {};
  Asset.byUri = {};
  closure_8 = Asset;
}
