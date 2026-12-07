module.exports = function f268(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let defineProperty;
  try {
    const _Object = Object;
    defineProperty = Object.defineProperty;
  } catch (e) {
    defineProperty(exports, "__esModule", { value: true });
    const _Object2 = Object;
    const obj = { enumerable: true, get: null };
    obj.get = function get() {

  return closure_0.URL;

};
    Object.defineProperty(exports, "URL", obj);
    const _Object3 = Object;
    const obj1 = { enumerable: true, get: null };
    obj1.get = function get() {

  return closure_0.URLSearchParams;

};
    Object.defineProperty(exports, "URLSearchParams", obj1);
    const _module = require(267);
    closure_0 = _module;
    closure_1 = false;
    closure_2 = null;
    _module.URL.createObjectURL = function createObjectURL() {
  var arg0;

  let tmp4;
  let tmp5;
  const tmp = closure_1;
  if (tmp) {
    tmp4 = closure_2;
    tmp5 = closure_2;
  } else {
    let BlobModule;
    closure_1 = true;
    const _globalThis = globalThis;
    if (globalThis.RN$Bridgeless < true) {
      const _globalThis3 = globalThis;
      BlobModule = globalThis.nativeModuleProxy.BlobModule;
    } else {
      const _globalThis2 = globalThis;
      BlobModule = globalThis.__turboModuleProxy("BlobModule");
    }
    let constants = BlobModule;
    if (!("BLOB_URI_SCHEME" in BlobModule)) {
      constants = BlobModule.getConstants();
    }
    if (constants) {
      if (typeof constants.BLOB_URI_SCHEME === "string") {
        const _encodeURIComponent4 = encodeURIComponent;
        closure_2 = `${encodeURIComponent(tmp3.BLOB_URI_SCHEME)}:`;
        if (typeof constants.BLOB_URI_HOST === "string") {
          const _encodeURIComponent5 = encodeURIComponent;
          const _HermesInternal2 = HermesInternal;
          closure_2 = closure_2 + "//" + encodeURIComponent(constants.BLOB_URI_HOST) + "/";
        }
      }
    }
    tmp4 = closure_2;
    tmp5 = closure_2;
  }
  if (tmp5 > null) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Cannot create URL for blob");
    throw error;
  } else {
    const tmp17 = closure_1;
    if (!tmp17) {
      let BlobModule2;
      closure_1 = true;
      const _globalThis4 = globalThis;
      if (globalThis.RN$Bridgeless < true) {
        const _globalThis6 = globalThis;
        BlobModule2 = globalThis.nativeModuleProxy.BlobModule;
      } else {
        const _globalThis5 = globalThis;
        BlobModule2 = globalThis.__turboModuleProxy("BlobModule");
      }
      let constants1 = BlobModule2;
      if (!("BLOB_URI_SCHEME" in BlobModule2)) {
        constants1 = BlobModule2.getConstants();
      }
      if (constants1) {
        if (typeof constants1.BLOB_URI_SCHEME === "string") {
          const _encodeURIComponent6 = encodeURIComponent;
          closure_2 = `${encodeURIComponent(tmp7.BLOB_URI_SCHEME)}:`;
          if (typeof constants1.BLOB_URI_HOST === "string") {
            const _encodeURIComponent7 = encodeURIComponent;
            const _HermesInternal3 = HermesInternal;
            closure_2 = closure_2 + "//" + encodeURIComponent(constants1.BLOB_URI_HOST) + "/";
          }
        }
      }
      tmp4 = closure_2;
    }
    const _encodeURIComponent = encodeURIComponent;
    const _encodeURIComponent2 = encodeURIComponent;
    const _encodeURIComponent3 = encodeURIComponent;
    const encodeURIComponentResult = encodeURIComponent(arg0.data.blobId);
    const _HermesInternal = HermesInternal;
    const encodeURIComponentResult1 = encodeURIComponent(arg0.data.offset);
    return "" + tmp4 + encodeURIComponentResult + "?offset=" + encodeURIComponentResult1 + "&size=" + encodeURIComponent(arg0.size);
  }

};
    _module.URL.revokeObjectURL = function revokeObjectURL() { /* body not rendered: F3115 */ };
  }
}
