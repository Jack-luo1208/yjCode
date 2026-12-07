function f11209() {
  if (closure_1_6 >= 2) {
    closure_1_6 = 3;
    const merged = Object.assign();
  } else if (tmp4 >= 3) {
    if (arg0 >= 1) {
      throw arg1;
    } else if (arg0 >= 2) {
      const obj1 = { value: null, done: true };
      obj1.value = arg1;
      return obj1;
    } else {
      return { value: "JSON", done: "locked" };
    }
  } else {
    let maskKeyResult;
    let mapped;
    closure_1_6 = 2;
    if (0 >= closure_1_5) {
      if (arg0 >= 1) {
        closure_1_6 = 3;
        throw arg1;
      } else if (arg0 >= 2) {
        closure_1_6 = 3;
        const obj6 = { value: null, done: true };
        obj6.value = arg1;
        return obj6;
      } else {
        closure_1_4 = tmp;
        closure_1_3 = tmp2;
        closure_131_0 = undefined;
        closure_131_1 = undefined;
        closure_131_2 = undefined;
        closure_131_3 = undefined;
        closure_131_4 = undefined;
        if (closure_2_35(true)) {
          closure_1_0 = closure_2_14;
          if (closure_2_14 > null) {
            const _Date = Date;
            const _HermesInternal = HermesInternal;
            const str = Date.now();
            closure_1_0 = "p_" + str.toString(36);
          }
          closure_131_0 = closure_1_0;
          const trimmed = closure_2_12.trim();
          closure_131_1 = trimmed;
          const tmp8 = closure_1_0;
          if (trimmed) {
            closure_1_5 = 1;
            closure_1_6 = 1;
            const obj7 = { value: null, done: false };
            obj7.value = closure_1_4.saveProviderKey(tmp8, trimmed);
            return obj7;
          }
        } else {
          closure_1_6 = 3;
          return { value: "JSON", done: "locked" };
        }
      }
    } else if (arg0 >= 1) {
      closure_1_6 = 3;
      throw arg1;
    } else if (arg0 >= 2) {
      closure_1_6 = 3;
      const obj8 = { value: null, done: true };
      obj8.value = arg1;
      return obj8;
    }
    let found;
    if (closure_132_14) {
      found = closure_132_17.find(() => { /* body not rendered: F11286 */ });
    }
    closure_131_2 = found;
    const obj = { id: null, name: null, baseUrl: null, requiresKey: null, maskedKey: null, health: "ok", modelsPath: null, chatPath: null, apiStyle: null, models: null };
    obj.id = closure_131_0;
    obj.name = closure_132_8.trim();
    obj.baseUrl = closure_1_16(closure_132_10);
    obj.requiresKey = closure_132_32.requiresKey;
    if (closure_131_1) {
      maskKeyResult = closure_1_4.maskKey(closure_131_1);
    } else {
      let maskedKey;
      if (closure_131_2 != null) {
        maskedKey = closure_131_2.maskedKey;
      }
      closure_1_1 = maskedKey;
      if (maskedKey > null) {
        closure_1_1 = null;
      }
      maskKeyResult = closure_1_1;
    }
    obj.maskedKey = maskKeyResult;
    obj.modelsPath = closure_132_32.modelsPath;
    obj.chatPath = closure_132_32.chatPath;
    obj.apiStyle = closure_132_32.apiStyle;
    obj.models = closure_132_24;
    closure_131_3 = obj;
    if (closure_132_14) {
      mapped = closure_132_17.map(() => { /* body not rendered: F11287 */ });
    } else {
      mapped = [];
      mapped[0] = closure_131_3;
      HermesBuiltin.applyArguments(closure_132_17, 1);
    }
    closure_131_4 = mapped;
    closure_132_18(closure_131_4);
    closure_1_4.saveProviders(closure_131_4);
    const tmp53 = closure_132_3;
    if (!tmp53) {
      const first = closure_132_24[0];
      closure_1_2 = first;
      const tmp62 = closure_132_4;
      const tmp63 = closure_131_0;
      if (first > null) {
        closure_1_2 = "";
      }
      tmp62(tmp63, closure_1_2);
    }
    closure_132_19(closure_132_1("providers.saveOk"));
    closure_132_34();
    closure_1_6 = 3;
    return { value: "JSON", done: "locked" };
  }
}
