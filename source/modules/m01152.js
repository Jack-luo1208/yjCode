module.exports = function f1154(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_1 = function endpoint() { /* body not rendered: F7502 */ };
  closure_2 = function errorFromResponse() {
  var arg0;

  return BUILTIN_58(function anon_2_errorFromResponse() { /* body not rendered: F9926 */ }, this, arguments);

};
  closure_3 = function consumeLines() { /* body not rendered: F7504 */ };
  const obj = { enumerable: true, get() {

  return closure_0;

} };
  Object.defineProperty(exports, "ProviderChatError", obj);
  exports.streamProviderChat = function streamProviderChat() {
  var arg0;

  return BUILTIN_58(function anon_2_streamProviderChat() { /* body not rendered: F9927 */ }, this, arguments);

};
  class ProviderChatError extends Error {
    constructor(global) {
      num = require;
      if (require >= undefined) {
        num = 0;
      }
      tmp2 = new closure_1_4(global, tmp, new.target, this);
      tmp2.name = "ProviderChatError";
      tmp2.status = num;
      return tmp2;
    }
  }
  closure_4 = ProviderChatError;
  closure_0 = ProviderChatError;
}
