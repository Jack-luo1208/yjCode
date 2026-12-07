module.exports = function f1124(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_7 = function chatsFile() {

  const file = new closure_0.File(closure_0.Paths.document, closure_4);
  return file;

};
  closure_8 = function persistConversations() {

  return BUILTIN_58(function anon_0_persistConversations() { /* body not rendered: F9815 */ }, this, arguments);

};
  const obj = { enumerable: true, get() {

  return closure_1;

} };
  Object.defineProperty(exports, "CONTEXT_WINDOW", obj);
  exports.loadConversations = function loadConversations() {

  return BUILTIN_58(function anon_2_loadConversations() { /* body not rendered: F9813 */ }, this, arguments);

};
  exports.clearConversationStorage = function clearConversationStorage() {

  return BUILTIN_58(function anon_0_clearConversationStorage() { /* body not rendered: F9816 */ }, this, arguments);

};
  exports.listConversations = function listConversations() {

  const arr = Array.from(closure_3.values());
  return arr.sort(() => { /* body not rendered: F9817 */ });

};
  exports.getConversation = function getConversation() {
  var arg0;

  const value = closure_3.get(arg0);
  const obj = closure_3;
  if (value) {
    return value;
  } else {
    const obj1 = { id: null, title: "", messages: null };
    obj1.id = arg0;
    obj1.messages = [];
    const result = obj.set(arg0, obj1);
    return obj1;
  }

};
  exports.saveConversation = function saveConversation() {
  var arg0;

  const result = closure_3.set(arg0.id, arg0);
  const tmp2 = closure_6;
  if (tmp2) {
    const _clearTimeout = clearTimeout;
    clearTimeout(closure_6);
  }
  closure_6 = setTimeout(function() {

  closure_6 = null;
  closure_8();

}, 400);

};
  exports.createMessage = function createMessage() {
  var arg0;

  let tokens = arg0.tokens;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ tokens: 0 }));
  const obj = { id: null, at: null, tokens: null };
  closure_2 = closure_2 + 1;
  const str = Date.now();
  obj.id = "" + "msg" + "_" + str.toString(36) + "_" + closure_2;
  const date = new Date();
  obj.at = date.toISOString();
  if (tokens > null) {
    const _Math = Math;
    tokens = Math.ceil(arraySpreadResult.content.length / 4);
  }
  obj.tokens = tokens;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  return obj;

};
  exports.forkConversation = function forkConversation() {
  var arg0, arg1;

  const obj = closure_3;
  let value = closure_3.get(arg0);
  if (!value) {
    const obj1 = { id: null, title: "", messages: null };
    obj1.id = arg0;
    obj1.messages = [];
    const result = obj.set(arg0, obj1);
    value = obj1;
  }
  const messages = value.messages;
  const substr = messages.slice(0, arg1 + 1);
  const obj4 = { id: null, title: null, messages: null, forkedFrom: null };
  closure_2 = closure_2 + 1;
  const mapped = substr.map(function() {
  var arg0;

  const obj = {};
  HermesBuiltin.arraySpread(obj, arg0);
  closure_2 = closure_2 + 1;
  const str = Date.now();
  obj.id = "" + "msg" + "_" + str.toString(36) + "_" + closure_2;
  obj.reasoningOpen = false;
  return obj;

});
  const str = Date.now();
  obj4.id = "" + "fork" + "_" + str.toString(36) + "_" + closure_2;
  obj4.title = value.title;
  obj4.messages = mapped;
  obj4.forkedFrom = arg0;
  const result1 = obj.set(obj4.id, obj4);
  const tmp5 = closure_6;
  if (tmp5) {
    const _clearTimeout = clearTimeout;
    clearTimeout(closure_6);
  }
  closure_6 = setTimeout(function() {

  closure_6 = null;
  closure_8();

}, 400);
  return obj4;

};
  exports.formatTime = function formatTime() { /* body not rendered: F7284 */ };
  closure_0 = require(1123);
  closure_1 = 128000;
  closure_2 = 0;
  closure_3 = new Map();
  closure_4 = "workbuddy-chats.json";
  closure_5 = false;
  closure_6 = null;
  const map = new Map();
}
