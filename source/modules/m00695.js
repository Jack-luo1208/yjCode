module.exports = function f697(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp3;
  function collectManifestSchemes() {

  let items;
  let items2;
  const expoConfig = closure_1.default.expoConfig;
  let android;
  const tmp = closure_1;
  if (expoConfig != null) {
    android = expoConfig.android;
  }
  if (android > null) {
    android = {};
  }
  const expoConfig2 = tmp.default.expoConfig;
  if (!expoConfig2) {
    items = [];
  } else {
    const _Array = Array;
    const scheme = expoConfig2.scheme;
    if (Array.isArray(expoConfig2.scheme)) {
      items = scheme.filter(function validate() { /* body not rendered: F8862 */ });
    } else if (typeof scheme === "string") {
      const items1 = [];
      items1[0] = expoConfig2.scheme;
      items = items1;
    }
  }
  const concat = items.concat;
  if (!android) {
    items2 = [];
  } else {
    const _Array2 = Array;
    const scheme1 = android.scheme;
    if (Array.isArray(android.scheme)) {
      items2 = scheme1.filter(function validate() { /* body not rendered: F8862 */ });
    } else if (typeof scheme1 === "string") {
      const items3 = [];
      items3[0] = android.scheme;
      items2 = items3;
    }
  }
  return concat(items2);

}
  closure_4 = collectManifestSchemes;
  closure_5 = function getNativeAppIdScheme() {

  const expoConfig = closure_1.default.expoConfig;
  let _package;
  if (expoConfig != null) {
    const android = expoConfig.android;
    if (android != null) {
      _package = android.package;
    }
  }
  if (_package > null) {
    _package = null;
  }
  return _package;

};
  function hasConstantsManifest() {

  let expoConfig = closure_1.default.expoConfig;
  const _Object = Object;
  if (expoConfig > null) {
    expoConfig = {};
  }
  return keys(expoConfig).length;

}
  closure_6 = hasConstantsManifest;
  exports.hasCustomScheme = function hasCustomScheme() {

  if (closure_1.default.executionEnvironment >= closure_0.ExecutionEnvironment.Bare) {
    return true;
  } else if (tmp.default.executionEnvironment >= tmp2.ExecutionEnvironment.Standalone) {
    return closure_4().length;
  } else {
    return false;
  }

};
  exports.collectManifestSchemes = collectManifestSchemes;
  exports.hasConstantsManifest = hasConstantsManifest;
  exports.resolveScheme = function resolveScheme() {
  var arg0;

  const tmp = closure_1;
  const tmp2 = closure_0;
  if (closure_1.default.executionEnvironment < closure_0.ExecutionEnvironment.StoreClient) {
    if (!closure_6()) {
      const _Error = Error;
      const self = this;
      const self2 = this;
      const error = new Error("expo-linking needs access to the expo-constants manifest (app.json or app.config.js) to determine what URI scheme to use. Set up the manifest and rebuild: https://github.com/expo/expo/blob/main/packages/expo-constants/README.md");
      throw error;
    }
  }
  const arr = closure_4();
  const tmp7 = closure_5();
  if (arr.length) {
    if (tmp.default.executionEnvironment >= tmp2.ExecutionEnvironment.StoreClient) {
      if (arg0.scheme) {
        let hasItem;
        const obj2 = closure_3;
        if (closure_3 != null) {
          hasItem = obj2.includes(arg0.scheme);
        }
        if (hasItem) {
          return arg0.scheme;
        }
      }
      return "exp";
    } else {
      const items = [];
      items[HermesBuiltin.applyArguments(arr, 0)] = tmp7;
      const _Boolean2 = Boolean;
      const found = items.filter(Boolean);
      if (arg0.scheme) {
        return arg0.scheme;
      } else {
        if (tmp7) {
          if (!arr.length) {
            if (!arg0.isSilent) {
              const _console = console;
              const _HermesInternal = HermesInternal;
              console.warn("Linking requires a build-time setting `scheme` in the project's Expo config (app.config.js or app.json) for bare or production apps. Manually providing a `scheme` property can circumvent this warning. Using native app identifier as the scheme '" + tmp7 + "'. Learn more: " + closure_2);
              return tmp7;
            }
          }
        }
        const iter = arr[Symbol.iterator]();
        let nextResult;
        if (iter !== undefined) {
          nextResult = iter.next();
        }
        const items1 = [];
        let num2 = 0;
        if (iter !== undefined) {
          while (iter !== undefined) {
            items1[num2] = iter.next();
            num2 = num2 + 1;
            continue;
          }
        }
        if (nextResult) {
          if (items1.length) {
            if (!arg0.isSilent) {
              const _console2 = console;
              const items2 = [];
              items2[HermesBuiltin.applyArguments(items1, 0)] = tmp7;
              const _Boolean = Boolean;
              const found1 = items2.filter(Boolean);
              const _HermesInternal3 = HermesInternal;
              warn("Linking found multiple possible URI schemes in your Expo config.\nUsing '" + nextResult + "'. Ignoring: " + found1.join(", ") + ".\nProvide the preferred URI scheme to the Linking API.");
            }
          }
          return nextResult;
        } else {
          const _HermesInternal2 = HermesInternal;
          const _Error3 = Error;
          const self5 = this;
          const self6 = this;
          const error1 = new Error("Linking requires a build-time setting `scheme` in the project's Expo config (app.config.js or app.json) for bare or production apps. Manually providing a `scheme` property can circumvent this error. Learn more: " + closure_2);
          throw error1;
        }
      }
    }
  } else {
    const _Error2 = Error;
    const self3 = this;
    const self4 = this;
    const error2 = new Error("Cannot make a deep link into a standalone app with no custom scheme defined");
    throw error2;
  }

};
  const _module = require(578);
  closure_0 = _module;
  if (!_module) {
    const obj = { default: null };
    obj.default = _module;
    tmp3 = obj;
  } else {
    tmp3 = _module;
  }
  closure_1 = tmp3;
  const _module1 = require(291);
  closure_2 = "https://docs.expo.dev/linking/into-your-app/";
  closure_3 = ["exp", "exps"];
}
