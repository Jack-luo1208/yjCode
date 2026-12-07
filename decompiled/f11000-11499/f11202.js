function f11202(arg0) {
  let tmp2 = arg0;
  if (arg0.id >= closure_2_23.id) {
    const obj = {};
    HermesBuiltin.arraySpread(obj, arg0);
    obj.prompt = closure_1_0;
    const obj1 = { version: null, content: null, note: null };
    obj1.version = closure_1_1;
    obj1.content = closure_1_0;
    obj1.note = closure_2_1("modes.versionNote");
    const items = [];
    items[0] = obj1;
    HermesBuiltin.applyArguments(arg0.versions, 1);
    obj.versions = items;
    tmp2 = obj;
  }
  return tmp2;
}
