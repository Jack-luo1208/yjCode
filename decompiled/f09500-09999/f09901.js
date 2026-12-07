function f9901() {
  try {
  } catch (e) {
    const conversation = closure_2_9.getConversation(closure_1_4);
    const found = closure_1_7.find(() => { /* body not rendered: F10953 */ });
    let title = conversation.title;
    const tmp2 = closure_2_9;
    const tmp5 = closure_1_7;
    if (!title) {
      let str = "";
      if (found) {
        const str2 = found.content;
        const trimmed = str2.trim();
        str = trimmed.slice(0, 28);
      }
      title = str;
    }
    const obj = {};
    const saveConversation = tmp2.saveConversation;
    HermesBuiltin.arraySpread(obj, conversation);
    obj.title = title;
    obj.messages = tmp5;
    saveConversation(obj);
    if (title < closure_1_5) {
      closure_1_6(title);
    }
  }
}
