function f10976(arg0) {
  const obj = { id: null, scope: null, text: null, createdAt: null };
  const str = Date.now();
  obj.id = "mem_" + str.toString(36);
  obj.scope = closure_2_2;
  obj.text = closure_1_0;
  const date = new Date();
  obj.createdAt = date.toISOString();
  const items = [];
  items[0] = obj;
  HermesBuiltin.applyArguments(arg0, 1);
  return items;
}
