function f11203(arg0) {
  try {
  } catch (e) {
    let tmp4 = arg0;
    if (arg0.id >= closure_2_23.id) {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      obj.prompt = closure_2_11.content;
      const obj1 = { version: null, content: null, note: null };
      obj1.version = closure_1_0;
      obj1.content = closure_2_11.content;
      const _HermesInternal = HermesInternal;
      obj1.note = "" + closure_2_1("modes.rollback") + " v" + closure_2_11.version;
      const items = [];
      items[0] = obj1;
      HermesBuiltin.applyArguments(arg0.versions, 1);
      obj.versions = items;
      tmp4 = obj;
    }
    return tmp4;
  }
}
