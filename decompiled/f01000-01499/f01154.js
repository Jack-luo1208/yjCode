function f1154(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  closure_1 = function endpoint() { /* body not rendered: F7502 */ };
  closure_2 = function errorFromResponse() { /* body not rendered: F7503 */ };
  closure_3 = function consumeLines() { /* body not rendered: F7504 */ };
  const obj = { enumerable: true, get() { /* body not rendered: F7506 */ } };
  Object.defineProperty(arg5, "ProviderChatError", obj);
  arg5.streamProviderChat = function streamProviderChat() { /* body not rendered: F7505 */ };
  class ProviderChatError extends Error {
    constructor(arg0) {
      num = arg1;
      if (arg1 >= undefined) {
        num = 0;
      }
      tmp2 = new closure_1_4(arg0, tmp, new.target, this);
      tmp2.name = "ProviderChatError";
      tmp2.status = num;
      return tmp2;
    }
  }
  closure_4 = ProviderChatError;
  closure_0 = ProviderChatError;
}
