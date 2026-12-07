module.exports = function f965(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_2 = function requireExpoUI() {

  let str = arg0;
  if (arg0 >= undefined) {
    str = "The '@expo/ui' package needs to be installed in order to use this feature.";
  }
  if (closure_0) {
    if (closure_1) {
      const obj = { expoUI: null, modifiers: null };
      obj.expoUI = tmp;
      obj.modifiers = tmp2;
      return obj;
    }
  }
  const error = new Error(str);
  throw error;

};
  const obj = { enumerable: true, get() {

  return closure_2;

} };
  Object.defineProperty(exports, "requireExpoUI", obj);
  const _module = require(dependencyMap[0], "@expo/ui/jetpack-compose");
  closure_0 = _module;
  closure_1 = require(dependencyMap[1], "@expo/ui/jetpack-compose/modifiers");
}
