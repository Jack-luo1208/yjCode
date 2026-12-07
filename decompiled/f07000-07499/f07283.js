function forkConversation(arg0, arg1) {
  const obj = closure_1_3;
  let value = closure_1_3.get(arg0);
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
  closure_1_2 = closure_1_2 + 1;
  const mapped = substr.map(function() { /* body not rendered: F9818 */ });
  const str = Date.now();
  obj4.id = "" + "fork" + "_" + str.toString(36) + "_" + closure_1_2;
  obj4.title = value.title;
  obj4.messages = mapped;
  obj4.forkedFrom = arg0;
  const result1 = obj.set(obj4.id, obj4);
  const tmp5 = closure_1_6;
  if (tmp5) {
    const _clearTimeout = clearTimeout;
    clearTimeout(closure_1_6);
  }
  closure_1_6 = setTimeout(function() { /* body not rendered: F9814 */ }, 400);
  return obj4;
}
