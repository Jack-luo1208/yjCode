function getConversation(arg0) {
  const value = closure_1_3.get(arg0);
  const obj = closure_1_3;
  if (value) {
    return value;
  } else {
    const obj1 = { id: null, title: "", messages: null };
    obj1.id = arg0;
    obj1.messages = [];
    const result = obj.set(arg0, obj1);
    return obj1;
  }
}
