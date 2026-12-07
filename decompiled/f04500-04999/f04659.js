function fromModule(arg0) {
  if (typeof arg0 === "string") {
    return closure_1_9.fromURI(arg0);
  } else {
    let tmp = arg0 && typeof arg0 === "object";
    if (tmp) {
      tmp = "uri" in arg0;
    }
    if (tmp) {
      tmp = typeof arg0.uri === "string";
    }
    if (tmp) {
      const str5 = closure_1_2.getFileExtension(arg0.uri);
      let substr = str5;
      const tmp13 = closure_1_9;
      if (str5.startsWith(".")) {
        substr = str5.substring(1);
      }
      const size1 = { name: "", type: null, hash: null, uri: null, width: null, height: null };
      size1.type = substr;
      ({ uri: obj2.uri, width: obj2.width, height: obj2.height } = arg0);
      const self4 = this;
      return new tmp13(size1);
    } else {
      const AssetRegistry = closure_1_0.AssetRegistry;
      const size = AssetRegistry.getAssetByID(arg0);
      if (size) {
        if (closure_1_5.IS_ENV_WITH_LOCAL_ASSETS) {
          return closure_1_9.fromMetadata(size);
        } else {
          const uri = closure_1_6.default(arg0).uri;
          const size2 = { name: null, type: null, hash: null, uri: null, width: null, height: null };
          ({ name: obj.name, type: obj.type, hash: obj.hash } = size);
          size2.uri = uri;
          ({ width: obj.width, height: obj.height } = size);
          const self3 = this;
          const tmp10 = new closure_1_9(size2);
          const tmp8 = closure_1_9;
          if (!uri.includes(":")) {
            if (size.width) {
              tmp10.localUri = tmp10.uri;
              tmp10.downloaded = true;
            }
          }
          tmp8.byHash[size.hash] = tmp10;
          return tmp10;
        }
      } else {
        const _Error = Error;
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const error = new Error("Module \"" + arg0 + "\" is missing from the asset registry");
        throw error;
      }
    }
  }
}
