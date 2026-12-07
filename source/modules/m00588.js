module.exports = function f590(global, require, importDefault, importAll, module, exports, dependencyMap) {
  exports.isRunningInExpoGo = function isRunningInExpoGo() {

  return closure_1 != null;

};
  exports.getExpoGoProjectConfig = function getExpoGoProjectConfig() {

  let projectConfig;
  if (closure_1 != null) {
    projectConfig = closure_1.projectConfig;
  }
  if (projectConfig > null) {
    projectConfig = null;
  }
  return projectConfig;

};
  closure_0 = require(291);
  closure_1 = (function() {

  return closure_0.requireNativeModule("ExpoGo");

})();
}
