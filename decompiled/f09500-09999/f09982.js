function createMode() {
  const trimmed = closure_14.trim();
  if (trimmed) {
    const found = closure_3.find(() => { /* body not rendered: F10996 */ });
    if (found) {
      let _prompt;
      if (!found.locked) {
        _prompt = found.prompt;
      }
      const obj = { id: null, key: null, name: null, builtin: false, enabled: true, locked: false, prompt: null, versions: null };
      const _Date = Date;
      const _HermesInternal = HermesInternal;
      const str3 = Date.now();
      obj.id = "m_custom_" + str3.toString(36);
      let str5;
      if (found != null) {
        str5 = found.key;
      }
      if (str5 > null) {
        str5 = "standard";
      }
      obj.key = str5;
      obj.name = trimmed;
      obj.prompt = _prompt;
      const obj1 = { version: 1, content: null, note: null };
      obj1.content = _prompt;
      obj1.note = closure_1("modes.versionNote");
      const items = [];
      items[0] = obj1;
      obj.versions = items;
      closure_0 = obj;
      closure_4(() => { /* body not rendered: F10997 */ });
      closure_13(false);
      closure_15("");
      closure_18(null);
      closure_6(obj.id);
      closure_8(obj.prompt);
      closure_10(null);
      closure_22(null);
      closure_21(null);
    }
    const first = closure_1_4.BUILTIN_MODES[0];
    let str2;
    if (first != null) {
      str2 = first.prompt;
    }
    if (str2 > null) {
      str2 = "";
    }
    _prompt = str2;
  } else {
    closure_18(closure_1("modes.validationName"));
  }
}
