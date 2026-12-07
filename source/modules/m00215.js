module.exports = function f217(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  global.__fetchSegment = function __fetchSegment() {
  var arg0, arg1, arg2;

  closure_129_0 = arg2;
  const _default = closure_0(closure_1[0]).default;
  const segment = _default.fetchSegment(arg0, arg1, function() {
  var arg0;

  const tmp = arg0;
  if (tmp) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error(arg0.message);
    error.code = arg0.code;
    closure_0(error);
  } else {
    closure_0(null);
  }

});

};
}
