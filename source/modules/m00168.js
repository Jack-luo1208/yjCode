module.exports = function f170(global, require, importDefault, importAll, module, exports, dependencyMap) {
  if (global.RN$useAlwaysAvailableJSErrorHandling < true) {
    const _default = require(41).default;
    closure_0 = _default;
    closure_1 = require(166).default;
    const result = _default.installConsoleErrorReporter();
    if (!global.__fbDisableExceptionsManager) {
      const _default2 = require(30).default;
      _default2.setGlobalHandler(function handleError() {
  var arg0, arg1;

  closure_0.handleException(arg0, arg1);

});
    }
  }
}
