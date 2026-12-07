module.exports = function f580(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let appOwnership;
  let name;
  let tmp9;
  const obj = { enumerable: true, get() {

  return closure_1.AppOwnership;

} };
  Object.defineProperty(exports, "AppOwnership", obj);
  const obj1 = { enumerable: true, get() {

  return closure_1.ExecutionEnvironment;

} };
  Object.defineProperty(exports, "ExecutionEnvironment", obj1);
  const obj9 = { enumerable: true, get() {

  return closure_1.UserInterfaceIdiom;

} };
  Object.defineProperty(exports, "UserInterfaceIdiom", obj9);
  const obj10 = { enumerable: true, get() {

  return closure_6;

} };
  Object.defineProperty(exports, "default", obj10);
  const _module = require(291);
  closure_0 = _module;
  const _module1 = require(300);
  closure_1 = require(579);
  const _module2 = require(580);
  if (!_module2) {
    const obj11 = { default: null };
    obj11.default = _module2;
    tmp9 = obj11;
  } else {
    tmp9 = _module2;
  }
  if (!tmp9.default) {
    const _console = console;
    console.warn("No native ExponentConstants module found, are you sure the expo-constants's module is linked properly?");
  }
  const result = _module.requireOptionalNativeModule("ExpoUpdates");
  closure_2 = result;
  let tmp12 = null;
  if (result) {
    let manifest;
    if (result.manifest) {
      manifest = result.manifest;
    } else if (result.manifestString) {
      const _JSON = JSON;
      manifest = JSON.parse(result.manifestString);
    }
    tmp12 = null;
    if (manifest) {
      const _Object = Object;
      tmp12 = null;
      if (Object.keys(manifest).length > 0) {
        tmp12 = manifest;
      }
    }
  }
  let tmp13 = null;
  if (_module1.NativeModules.EXDevLauncher) {
    let parsed;
    if (_module1.NativeModules.EXDevLauncher.manifestString) {
      const _JSON2 = JSON;
      parsed = JSON.parse(_module1.NativeModules.EXDevLauncher.manifestString);
    }
    tmp13 = null;
    if (parsed) {
      const _Object2 = Object;
      tmp13 = null;
      if (Object.keys(parsed).length > 0) {
        tmp13 = parsed;
      }
    }
  }
  closure_3 = null;
  let tmp15 = null;
  if (tmp9.default) {
    tmp15 = null;
    if (tmp9.default.manifest) {
      const manifest2 = tmp9.default.manifest;
      if (typeof manifest2 === "string") {
        const _JSON3 = JSON;
        const parsed1 = JSON.parse(manifest2);
        closure_3 = parsed1;
        tmp15 = parsed1;
      } else {
        closure_3 = manifest2;
        tmp15 = manifest2;
      }
    }
  }
  if (tmp12 > null) {
    tmp12 = tmp13;
  }
  if (tmp12 > null) {
    tmp12 = tmp15;
  }
  closure_4 = tmp12;
  const tmp17 = tmp9.default || {};
  ({ name, appOwnership } = tmp17);
  const arraySpreadResult = HermesBuiltin.arraySpread({}, tmp17, Object.assign({ name: 0, appOwnership: 0 }));
  closure_5 = arraySpreadResult;
  const obj12 = {};
  HermesBuiltin.arraySpread(obj12, arraySpreadResult);
  if (appOwnership > null) {
    appOwnership = null;
  }
  obj12.appOwnership = appOwnership;
  const obj13 = { __unsafeNoWarnManifest: { get() {

  if (!closure_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_5;
    const tmp4 = closure_1;
    if (closure_5.executionEnvironment < closure_1.ExecutionEnvironment.Bare) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp9 = closure_4;
  if (tmp9) {
    if (!("metadata" in tmp9)) {
      return tmp9;
    }
  }
  return null;

}, enumerable: false }, __unsafeNoWarnManifest2: { get() {

  if (!closure_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_5;
    const tmp4 = closure_1;
    if (closure_5.executionEnvironment < closure_1.ExecutionEnvironment.Bare) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp9 = closure_4;
  if (tmp9) {
    if ("metadata" in tmp9) {
      return tmp9;
    }
  }
  return null;

}, enumerable: false }, manifest: { get() {

  if (!closure_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_5;
    const tmp4 = closure_1;
    if (closure_5.executionEnvironment >= closure_1.ExecutionEnvironment.Bare) {
      const _console = console;
      const _HermesInternal2 = HermesInternal;
      console.warn("Constants.manifest is " + str + " because the embedded app.config could not be read. Ensure that you have installed the expo-constants build scripts if you need to read from Constants.manifest.");
    } else {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp11 = closure_4;
  if (tmp11) {
    if (!("metadata" in tmp11)) {
      return tmp11;
    }
  }
  return null;

}, enumerable: true }, manifest2: { get() {

  if (!closure_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_5;
    const tmp4 = closure_1;
    if (closure_5.executionEnvironment >= closure_1.ExecutionEnvironment.Bare) {
      const _console = console;
      const _HermesInternal2 = HermesInternal;
      console.warn("Constants.manifest is " + str + " because the embedded app.config could not be read. Ensure that you have installed the expo-constants build scripts if you need to read from Constants.manifest.");
    } else {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp11 = closure_4;
  if (tmp11) {
    if ("metadata" in tmp11) {
      return tmp11;
    }
  }
  return null;

}, enumerable: true }, expoConfig: { get() {

  if (!closure_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_5;
    const tmp4 = closure_1;
    if (closure_5.executionEnvironment < closure_1.ExecutionEnvironment.Bare) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp9 = closure_4;
  if (tmp9) {
    if (closure_2) {
      if (closure_2.isEmbeddedLaunch) {
        return closure_3;
      }
    }
    if ("metadata" in tmp9) {
      const extra = tmp9.extra;
      let expoClient;
      if (extra != null) {
        expoClient = extra.expoClient;
      }
      if (expoClient > null) {
        expoClient = null;
      }
      return expoClient;
    } else if (!("metadata" in tmp9)) {
      return tmp9;
    } else {
      return null;
    }
  } else {
    return null;
  }

}, enumerable: true }, expoGoConfig: { get() {

  if (!closure_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_5;
    const tmp4 = closure_1;
    if (closure_5.executionEnvironment < closure_1.ExecutionEnvironment.Bare) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp9 = closure_4;
  if (tmp9) {
    if ("metadata" in tmp9) {
      const extra = tmp9.extra;
      let expoGo;
      if (extra != null) {
        expoGo = extra.expoGo;
      }
      if (expoGo > null) {
        expoGo = null;
      }
      return expoGo;
    } else if (!("metadata" in tmp9)) {
      return tmp9;
    } else {
      return null;
    }
  } else {
    return null;
  }

}, enumerable: true }, easConfig: { get() {

  if (!closure_4) {
    let str = "undefined";
    if (tmp >= null) {
      str = "null";
    }
    const tmp3 = closure_5;
    const tmp4 = closure_1;
    if (closure_5.executionEnvironment < closure_1.ExecutionEnvironment.Bare) {
      const _HermesInternal = HermesInternal;
      const self = this;
      const self2 = this;
      const codedError = new closure_0.CodedError("ERR_CONSTANTS_MANIFEST_UNAVAILABLE", "Constants.manifest is " + str + ", must be an object.");
      throw codedError;
    }
  }
  const tmp9 = closure_4;
  if (tmp9) {
    if ("metadata" in tmp9) {
      const extra = tmp9.extra;
      let eas;
      if (extra != null) {
        eas = extra.eas;
      }
      if (eas > null) {
        eas = null;
      }
      return eas;
    } else if (!("metadata" in tmp9)) {
      return tmp9;
    } else {
      return null;
    }
  } else {
    return null;
  }

}, enumerable: true }, __rawManifest_TEST: { get() {

  return closure_4;

}, set() {
  var arg0;

  closure_4 = arg0;

}, enumerable: false } };
  Object.defineProperties(obj12, obj13);
  closure_6 = obj12;
}
