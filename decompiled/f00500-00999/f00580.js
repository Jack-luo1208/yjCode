function f580(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let appOwnership;
  let name;
  let tmp9;
  const obj = { enumerable: true, get() { /* body not rendered: F4671 */ } };
  Object.defineProperty(exports, "AppOwnership", obj);
  const obj1 = { enumerable: true, get() { /* body not rendered: F4672 */ } };
  Object.defineProperty(exports, "ExecutionEnvironment", obj1);
  const obj9 = { enumerable: true, get() { /* body not rendered: F4673 */ } };
  Object.defineProperty(exports, "UserInterfaceIdiom", obj9);
  const obj10 = { enumerable: true, get() { /* body not rendered: F4674 */ } };
  Object.defineProperty(exports, "default", obj10);
  const _module = require(dependencyMap[0]);
  closure_0 = _module;
  const _module1 = require(dependencyMap[1]);
  closure_1 = require(dependencyMap[2]);
  const _module2 = require(dependencyMap[3]);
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
  const obj13 = { __unsafeNoWarnManifest: { get() { /* body not rendered: F4675 */ }, enumerable: false }, __unsafeNoWarnManifest2: { get() { /* body not rendered: F4676 */ }, enumerable: false }, manifest: { get() { /* body not rendered: F4677 */ }, enumerable: true }, manifest2: { get() { /* body not rendered: F4678 */ }, enumerable: true }, expoConfig: { get() { /* body not rendered: F4679 */ }, enumerable: true }, expoGoConfig: { get() { /* body not rendered: F4680 */ }, enumerable: true }, easConfig: { get() { /* body not rendered: F4681 */ }, enumerable: true }, __rawManifest_TEST: { get() { /* body not rendered: F4682 */ }, set() { /* body not rendered: F4683 */ }, enumerable: false } };
  Object.defineProperties(obj12, obj13);
  closure_6 = obj12;
}
