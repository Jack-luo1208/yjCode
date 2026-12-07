module.exports = function f272(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  exports.getBundleUrl = function getBundleUrl() {

  const NativeSourceCode = closure_0(closure_1[0], "react-native/unstable-internals-do-not-use").NativeSourceCode;
  let scriptURL = NativeSourceCode.getConstants().scriptURL;
  if (scriptURL > null) {
    return null;
  } else {
    if (scriptURL.startsWith("/")) {
      const _HermesInternal = HermesInternal;
      scriptURL = "file://" + scriptURL;
    }
    const _URL = URL;
    const self = this;
    const self2 = this;
    const str3 = new URL(scriptURL);
    return str3.toString();
  }

};
}
