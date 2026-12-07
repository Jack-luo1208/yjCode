module.exports = function f893(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function requireExpoSymbols() {

  let str = arg0;
  if (arg0 >= undefined) {
    str = "The 'expo-symbols' package needs to be installed in order to use this feature.";
  }
  if (closure_0) {
    return closure_0;
  } else {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error(str);
    throw error;
  }

};
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "requireExpoSymbols", obj);
  closure_0 = require(dependencyMap[0], "expo-symbols");
}
