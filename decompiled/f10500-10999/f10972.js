function f10972(arg0) {
  const obj = { id: null, name: null, content: null, enabled: true, version: 1, updatedAt: null };
  const str = Date.now();
  obj.id = "r_" + str.toString(36);
  obj.name = closure_1_0;
  obj.content = closure_1_1;
  const date = new Date();
  obj.updatedAt = date.toISOString();
  const items = [];
  items[0] = obj;
  HermesBuiltin.applyArguments(arg0, 1);
  return items;
}
